package data.impl;

import data.dao.OrderDao;
import data.driver.MySQLDriver;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;
import model.CategoryRevenue;
import model.DailyRevenue;
import model.Order;
import model.OrderItem;
import model.TopProduct;

/**
 * Don hang + thong ke doanh thu. createOrder() dung 1 transaction:
 * chen don, chen cac dong mon, lay id vua sinh ra; loi thi rollback.
 */
public class OrderImpl implements OrderDao {

    public int createOrder(int userId, String phone, String address, String note, List<CartItem> items) {
        if (items == null || items.isEmpty()) {
            return -1;
        }
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubTotal();
        }
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return -1;
        }
        int orderId = -1;
        try {
            con.setAutoCommit(false);
            String sqlOrder = "insert into orders(user_id, phone, address, note, total, status) values(?, ?, ?, ?, ?, 'Mới')";
            try (PreparedStatement sttm = con.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
                sttm.setInt(1, userId);
                sttm.setString(2, phone);
                sttm.setString(3, address);
                sttm.setString(4, note);
                sttm.setDouble(5, total);
                sttm.executeUpdate();
                try (ResultSet keys = sttm.getGeneratedKeys()) {
                    if (keys.next()) {
                        orderId = keys.getInt(1);
                    }
                }
            }
            if (orderId <= 0) {
                con.rollback();
                return -1;
            }
            String sqlItem = "insert into order_items(order_id, product_id, product_name, price, quantity) values(?, ?, ?, ?, ?)";
            try (PreparedStatement sttm = con.prepareStatement(sqlItem)) {
                for (CartItem item : items) {
                    sttm.setInt(1, orderId);
                    sttm.setInt(2, item.getProduct().getId());
                    sttm.setString(3, item.getProduct().getName());
                    sttm.setDouble(4, item.getProduct().getPrice());
                    sttm.setInt(5, item.getQuantity());
                    sttm.addBatch();
                }
                sttm.executeBatch();
            }
            con.commit();
            return orderId;
        } catch (SQLException ex) {
            try {
                con.rollback();
            } catch (SQLException ignored) {
            }
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return -1;
        } finally {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException ignored) {
            }
        }
    }

    public List<Order> findAll() {
        List<Order> lstOrder = new ArrayList<>();
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return lstOrder;
        }
        // Liet ke cot ro rang, dat ten rieng cho sdt giao hang va sdt tai khoan:
        // ca hai bang orders va users deu co cot "phone", de nguyen thi
        // TiDB/JDBC co the tra loi va danh sach don thanh trong.
        String sql = "select o.id, o.user_id, o.phone as delivery_phone, "
                + "o.address as delivery_address, o.note, o.total, o.status, o.created_at, "
                + "u.name as user_name, u.phone as user_phone from orders o "
                + "join users u on o.user_id = u.id order by o.created_at desc, o.id desc";
        try {
            try (PreparedStatement sttm = con.prepareStatement(sql);
                 ResultSet rs = sttm.executeQuery()) {
                while (rs.next()) {
                    String phone = rs.getString("delivery_phone");
                    if (phone == null || phone.isBlank()) {
                        phone = rs.getString("user_phone"); // don cu chua co sdt giao hang thi lay sdt tai khoan
                    }
                    lstOrder.add(new Order(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getString("user_name"),
                            phone,
                            rs.getString("delivery_address"),
                            rs.getString("note"),
                            rs.getDouble("total"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")));
                }
            }
            // Doc xong danh sach don moi lay chi tiet mon, khong chay truy van
            // long nhau trong luc dang doc ket qua cua truy van truoc.
            for (Order order : lstOrder) {
                order.setItems(findItemsByOrderId(con, order.getId()));
            }
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return lstOrder;
    }

    private List<OrderItem> findItemsByOrderId(Connection con, int orderId) throws SQLException {
        List<OrderItem> items = new ArrayList<>();
        String sql = "select * from order_items where order_id = ? order by id";
        try (PreparedStatement sttm = con.prepareStatement(sql)) {
            sttm.setInt(1, orderId);
            try (ResultSet rs = sttm.executeQuery()) {
                while (rs.next()) {
                    items.add(new OrderItem(
                            rs.getInt("id"),
                            rs.getInt("order_id"),
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity")));
                }
            }
        }
        return items;
    }

    private double queryDouble(String sql) {
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return 0;
        }
        try (PreparedStatement sttm = con.prepareStatement(sql);
             ResultSet rs = sttm.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return 0;
    }

    public boolean updateStatus(int orderId, String status) {
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return false;
        }
        String sql = "update orders set status = ? where id = ?";
        try (PreparedStatement sttm = con.prepareStatement(sql)) {
            sttm.setString(1, status);
            sttm.setInt(2, orderId);
            return sttm.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return false;
    }

    public double getTotalRevenue() {
        return queryDouble("select coalesce(sum(total), 0) from orders");
    }

    public int getOrderCount() {
        return (int) queryDouble("select count(*) from orders");
    }

    public double getRevenueToday() {
        return queryDouble("select coalesce(sum(total), 0) from orders where date(created_at) = curdate()");
    }

    public List<DailyRevenue> getRevenueByDate() {
        List<DailyRevenue> lst = new ArrayList<>();
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return lst;
        }
        String sql = "select date(created_at) as day, sum(total) as total from orders "
                + "where created_at >= date_sub(curdate(), interval 6 day) "
                + "group by date(created_at) order by day desc";
        try (PreparedStatement sttm = con.prepareStatement(sql);
             ResultSet rs = sttm.executeQuery()) {
            while (rs.next()) {
                lst.add(new DailyRevenue(rs.getString("day"), rs.getDouble("total")));
            }
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return lst;
    }

    public List<CategoryRevenue> getRevenueByCategory() {
        List<CategoryRevenue> lst = new ArrayList<>();
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return lst;
        }
        String sql = "select c.name as category_name, sum(oi.price * oi.quantity) as total "
                + "from order_items oi "
                + "join products p on oi.product_id = p.id "
                + "join categories c on p.id_category = c.id "
                + "group by c.name order by total desc";
        try (PreparedStatement sttm = con.prepareStatement(sql);
             ResultSet rs = sttm.executeQuery()) {
            while (rs.next()) {
                lst.add(new CategoryRevenue(rs.getString("category_name"), rs.getDouble("total")));
            }
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return lst;
    }

    public List<TopProduct> getTopProducts(int limit) {
        List<TopProduct> lst = new ArrayList<>();
        Connection con = MySQLDriver.getConnection();
        if (con == null) {
            return lst;
        }
        String sql = "select product_name, sum(quantity) as qty, sum(price * quantity) as revenue "
                + "from order_items group by product_name order by qty desc, revenue desc limit ?";
        try (PreparedStatement sttm = con.prepareStatement(sql)) {
            sttm.setInt(1, limit);
            try (ResultSet rs = sttm.executeQuery()) {
                while (rs.next()) {
                    lst.add(new TopProduct(rs.getString("product_name"), rs.getInt("qty"), rs.getDouble("revenue")));
                }
            }
        } catch (SQLException ex) {
            System.getLogger(OrderImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
        return lst;
    }
}
