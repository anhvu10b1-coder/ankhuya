package data.dao;

import data.impl.CategoryImpl;
import data.impl.MessageImpl;
import data.impl.OrderImpl;
import data.impl.ProductImpl;
import data.impl.UserImpl;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 */
public class Database {
    public static CategoryDao getCategoryDao(){
        return new CategoryImpl();
    }

    public static ProductDao getProductDao(){
        return new ProductImpl();
    }
    public static UserDao getUserDao(){
        return new UserImpl();
    }
    public static OrderDao getOrderDao(){
        return new OrderImpl();
    }
    public static MessageDao getMessageDao(){
        return new MessageImpl();
    }
}
