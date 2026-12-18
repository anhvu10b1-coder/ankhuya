package controller;

import data.dao.Database;
import data.utils.CartUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;
import model.Product;
import model.User;

/**
 * Dat hang: doc lai gia/tom kho hien tai tu DB (khong tin gia trong session),
 * tao don hang that, tru ton kho, xoa gio hang, hien trang thanh cong.
 * GET /order_success chi hien trang thanh cong sau khi dat hang.
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout", "/order_success"})
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("title", "Đặt hàng thành công — Ăn Khuya");
        request.getRequestDispatcher("/views/order_success.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List<CartItem> cart = CartUtils.getCart(session);
        if (cart == null || cart.isEmpty()) {
            session.setAttribute("cartMessage", "Giỏ hàng của bạn đang trống, chưa đặt được đơn nào.");
            response.sendRedirect("cart");
            return;
        }

        String phone = trim(request.getParameter("phone"));
        if (phone.isEmpty()) {
            phone = user.getPhone() == null ? "" : user.getPhone();
        }
        String address = trim(request.getParameter("address"));
        String note = trim(request.getParameter("note"));
        if (note.length() > 500) {
            note = note.substring(0, 500);
        }
        if (!phone.matches("^[0-9]{9,11}$")) {
            session.setAttribute("cartMessage", "Bạn nhập số điện thoại giao hàng gồm 9 - 11 chữ số nhé.");
            keepCheckoutInput(session, phone, address, note);
            response.sendRedirect("cart");
            return;
        }
        if (address.length() < 5 || address.length() > 500) {
            session.setAttribute("cartMessage", "Bạn nhập địa chỉ giao hàng để quán giao món tận nơi nhé.");
            keepCheckoutInput(session, phone, address, note);
            response.sendRedirect("cart");
            return;
        }

        // Doc lai gia va ton kho that tu DB, cat so luong theo ton kho.
        List<CartItem> freshItems = new ArrayList<>();
        List<String> unavailable = new ArrayList<>();
        for (CartItem item : cart) {
            Product fresh = Database.getProductDao().findById(item.getProduct().getId());
            if (fresh == null || !fresh.isStatus() || fresh.getQuantity() <= 0) {
                unavailable.add(item.getProduct().getName());
                continue;
            }
            int quantity = Math.min(item.getQuantity(), fresh.getQuantity());
            freshItems.add(new CartItem(fresh, quantity));
        }

        if (freshItems.isEmpty()) {
            session.setAttribute("cartMessage", "Các món trong giỏ đã hết hàng, bạn vui lòng chọn món khác.");
            response.sendRedirect("cart");
            return;
        }

        double total = 0;
        for (CartItem item : freshItems) {
            total += item.getSubTotal();
        }

        int orderId = Database.getOrderDao().createOrder(user.getId(), phone, address, note, freshItems);
        if (orderId <= 0) {
            session.setAttribute("cartMessage", "Đặt hàng chưa thành công, bạn thử lại sau ít phút nhé.");
            response.sendRedirect("cart");
            return;
        }

        for (CartItem item : freshItems) {
            Database.getProductDao().decreaseQuantity(item.getProduct().getId(), item.getQuantity());
        }

        cart.clear();
        session.setAttribute("cart", cart);
        session.setAttribute("orderId", orderId);
        session.setAttribute("orderTotal", total);
        session.setAttribute("orderItemCount", freshItems.size());
        session.setAttribute("qrUrl", "https://img.vietqr.io/image/970422-0342705492-compact2.png"
                + "?amount=" + Math.round(total)
                + "&addInfo=ANKHUYA%20" + orderId
                + "&accountName=NGUYEN%20HOANG%20ANH%20VU");
        session.setAttribute("orderPhone", phone);
        session.setAttribute("orderAddress", address);
        session.removeAttribute("checkoutPhone");
        session.removeAttribute("checkoutAddress");
        session.removeAttribute("checkoutNote");
        if (!unavailable.isEmpty()) {
            session.setAttribute("orderNote", "Lưu ý: " + String.join(", ", unavailable) + " đã hết hàng nên không có trong đơn này.");
        } else {
            session.removeAttribute("orderNote");
        }
        response.sendRedirect("order_success");
    }

    private void keepCheckoutInput(HttpSession session, String phone, String address, String note) {
        session.setAttribute("checkoutPhone", phone);
        session.setAttribute("checkoutAddress", address);
        session.setAttribute("checkoutNote", note);
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
