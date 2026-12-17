package data.impl;

import data.dao.ProductDao;
import data.driver.MySQLDriver;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;
import model.Product;

/**
 * Moi ham tu mo ket noi va dong lai bang try-with-resources,
 * tranh lam MySQL het ket noi khi web chay lau.
 */
public class ProductImpl implements ProductDao {

    private Product mapProduct(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int id_category = rs.getInt("id_category");
        String name = rs.getString("name");
        String image = rs.getString("image");
        double price = rs.getDouble("price");
        int quantity = rs.getInt("quantity");
        boolean status = rs.getBoolean("status");
        return new Product(id, id_category, image, name, price, quantity, status);
    }

    public List<Product> findAll(){
        List<Product> lstProduct = new ArrayList<>();
        String sql="select * from products";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return lstProduct;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql);
                 ResultSet rs = sttm.executeQuery()) {
                while(rs.next()){
                    lstProduct.add(mapProduct(rs));
                }
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return lstProduct;
    }

    /** Tim mon an theo ten (khong phan biet hoa/thuong nho collation cua DB). */
    public List<Product> findByKeyword(String keyword){
        List<Product> lstProduct = new ArrayList<>();
        String sql="select * from products where name like ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return lstProduct;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setString(1, "%" + keyword + "%");
                try (ResultSet rs = sttm.executeQuery()) {
                    while(rs.next()){
                        lstProduct.add(mapProduct(rs));
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return lstProduct;
    }

    public Product findById(int id){
        String sql="select * from products where id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return null;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, id);
                try (ResultSet rs = sttm.executeQuery()) {
                    if(rs.next()){
                        return mapProduct(rs);
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public void insert(int id_category,String image, String name, double price, int quantity, boolean status){
        String sql="insert into products(id_category, image, name, price, quantity, status) values(?,?,?,?,?,?)";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, id_category);
                sttm.setString(2, image);
                sttm.setString(3, name);
                sttm.setDouble(4, price);
                sttm.setInt(5, quantity);
                sttm.setBoolean(6, status);
                sttm.execute();
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void decreaseQuantity(int id, int quantity){
        String sql="update products set quantity = quantity - ? where id = ? and quantity >= ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, quantity);
                sttm.setInt(2, id);
                sttm.setInt(3, quantity);
                sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public boolean updateQuantity(int id, int quantity){
        String sql="update products set quantity = ? where id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return false;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, quantity);
                sttm.setInt(2, id);
                return sttm.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    public boolean updateStatus(int id, boolean status){
        String sql="update products set status = ? where id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return false;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setBoolean(1, status);
                sttm.setInt(2, id);
                return sttm.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    public boolean delete(int id){
        String sql="delete from products where id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return false;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, id);
                return sttm.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            // Mon da co trong don hang thi khoa ngoai chan xoa; servlet se bao admin an mon thay vi xoa.
            System.getLogger(ProductImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }
}
