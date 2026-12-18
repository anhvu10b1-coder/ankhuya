package data.dao;

import java.util.List;
import model.CartItem;
import model.CategoryRevenue;
import model.DailyRevenue;
import model.Order;
import model.TopProduct;

/** Truy van don hang va thong ke doanh thu cho trang admin. */
public interface OrderDao {
    /** Tao don hang + cac dong mon trong 1 transaction, tra ve id don moi (<=0 neu loi). */
    public int createOrder(int userId, String phone, String address, String note, List<CartItem> items);

    /** Tat ca don hang (moi nhat truoc), kem ten khach va cac dong mon. */
    public List<Order> findAll();
    /** Don hang cua mot khach, moi nhat truoc, de khach tu xem trang thai. */
    public List<Order> findByUserId(int userId);

    /** Doi trang thai don hang (admin bam tren trang Doanh thu), vd "Mới" -> "Hoàn thành". */
    public boolean updateStatus(int orderId, String status);

    /** Danh dau thanh toan khi admin thay tien vao tai khoan: "Chưa thanh toán" -> "Đã thanh toán". */
    public boolean updatePaymentStatus(int orderId, String paymentStatus);

    public double getTotalRevenue();

    public int getOrderCount();

    public double getRevenueToday();

    /** Doanh thu tung ngay trong 7 ngay gan nhat (chi ngay co don). */
    public List<DailyRevenue> getRevenueByDate();

    public List<CategoryRevenue> getRevenueByCategory();

    public List<TopProduct> getTopProducts(int limit);
}
