package data.utils;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;

/** Cac ham dung chung de thao tac gio hang trong session. */
public class CartUtils {
    private static final String CART_KEY = "cart";

    @SuppressWarnings("unchecked")
    public static List<CartItem> getCart(HttpSession session) {
        Object value = session.getAttribute(CART_KEY);
        if (value instanceof List<?>) {
            return (List<CartItem>) value;
        }

        List<CartItem> cart = new ArrayList<>();
        session.setAttribute(CART_KEY, cart);
        return cart;
    }

    public static int getCartCount(HttpSession session) {
        int count = 0;
        for (CartItem item : getCart(session)) {
            count += item.getQuantity();
        }
        return count;
    }

    public static double getCartTotal(HttpSession session) {
        double total = 0;
        for (CartItem item : getCart(session)) {
            total += item.getSubTotal();
        }
        return total;
    }
}
