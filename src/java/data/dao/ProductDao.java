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

}
