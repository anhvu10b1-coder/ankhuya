package data.dao;

import java.util.List;
import model.Product;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 */
public interface ProductDao {
    public List<Product> findAll();
    public List<Product> findByKeyword(String keyword);
    public Product findById(int id);
    public void insert(int id_category,String image, String name, double price, int quantity, boolean status);
    /** Tru so luong ton kho sau khi dat hang thanh cong. */
    public void decreaseQuantity(int id, int quantity);
    /** Admin dat lai so luong ton kho (0 = het mon). Tra ve true neu cap nhat duoc. */
    public boolean updateQuantity(int id, int quantity);
    /** Admin bat/tat ban mon (false = an mon khoi trang khach). */
    public boolean updateStatus(int id, boolean status);
    /** Admin xoa han mon. Tra ve false neu mon da nam trong don hang (khoa ngoai chan). */
    public boolean delete(int id);

}
