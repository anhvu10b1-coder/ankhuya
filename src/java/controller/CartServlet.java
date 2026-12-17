package controller;

import data.dao.Database;
import data.utils.CartUtils;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.CartItem;
import model.Product;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("title", "Giỏ hàng — Ăn Khuya");
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("cart", CartUtils.getCart(request.getSession()));
        request.setAttribute("cartCount", CartUtils.getCartCount(request.getSession()));
        request.setAttribute("cartTotal", CartUtils.getCartTotal(request.getSession()));
        request.setAttribute("cartMessage", request.getSession().getAttribute("cartMessage"));
        request.getSession().removeAttribute("cartMessage");
        request.setAttribute("checkoutPhone", request.getSession().getAttribute("checkoutPhone"));
        request.setAttribute("checkoutAddress", request.getSession().getAttribute("checkoutAddress"));
        request.setAttribute("checkoutNote", request.getSession().getAttribute("checkoutNote"));
        request.getRequestDispatcher("/views/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        List<CartItem> cart = CartUtils.getCart(request.getSession());
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addProduct(request, cart);
            response.sendRedirect("home");
            return;
        }

        int productId = parseInt(request.getParameter("productId"), -1);
        if ("remove".equals(action)) {
            cart.removeIf(item -> item.getProduct().getId() == productId);
        } else if ("update".equals(action)) {
            int quantity = parseInt(request.getParameter("quantity"), 1);
            for (CartItem item : cart) {
                if (item.getProduct().getId() == productId) {
                    if (quantity <= 0) {
                        quantity = 1;
                    }
                    int stock = item.getProduct().getQuantity();
                    if (stock <= 0) {
                        cart.remove(item);
                    } else {
                        item.setQuantity(Math.min(quantity, stock));
                    }
                    break;
                }
            }
        } else if ("clear".equals(action)) {
            cart.clear();
        }

        request.getSession().setAttribute("cart", cart);
        response.sendRedirect("cart");
    }

    private void addProduct(HttpServletRequest request, List<CartItem> cart) {
        int productId = parseInt(request.getParameter("productId"), -1);
        Product selected = null;
        for (Product product : Database.getProductDao().findAll()) {
            if (product.getId() == productId) {
                selected = product;
                break;
            }
        }

        if (selected == null || !selected.isStatus() || selected.getQuantity() <= 0) {
            request.getSession().setAttribute("cartMessage", "Sản phẩm hiện không có sẵn.");
            return;
        }

        for (CartItem item : cart) {
            if (item.getProduct().getId() == productId) {
                int newQuantity = item.getQuantity() + 1;
                item.setProduct(selected);
                item.setQuantity(Math.min(newQuantity, selected.getQuantity()));
                request.getSession().setAttribute("cartMessage", "Đã cập nhật giỏ hàng.");
                return;
            }
        }

        cart.add(new CartItem(selected, 1));
        request.getSession().setAttribute("cartMessage", "Đã thêm sản phẩm vào giỏ hàng.");
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }
}
