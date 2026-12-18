package controller;

import data.dao.Database;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Order;
import model.User;

/**
 * Trang "Don hang cua toi" (/myorders): khach xem cac don cua minh,
 * trang thai quan xu ly (Moi -> Da nhan -> Hoan thanh) va thanh toan.
 * Don chua thanh toan thi hien lai ma QR dung so tien de khach quet tra.
 * AuthFilter bat dang nhap truoc khi vao trang nay.
 */
@WebServlet(name = "MyOrdersServlet", urlPatterns = {"/myorders"})
public class MyOrdersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        List<Order> lstOrder = Database.getOrderDao().findByUserId(user.getId());
        Map<Integer, String> qrUrls = new HashMap<>();
        for (Order order : lstOrder) {
            if (!"Đã thanh toán".equals(order.getPaymentStatus())) {
                qrUrls.put(order.getId(),
                        "https://img.vietqr.io/image/970422-0342705492-compact2.png"
                        + "?amount=" + Math.round(order.getTotal())
                        + "&addInfo=ANKHUYA%20" + order.getId()
                        + "&accountName=NGUYEN%20HOANG%20ANH%20VU");
            }
        }
        request.setAttribute("title", "Đơn hàng của tôi — Ăn Khuya");
        request.setAttribute("lstOrder", lstOrder);
        request.setAttribute("qrUrls", qrUrls);
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.getRequestDispatcher("/views/myorders.jsp").forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Đơn hàng của tôi";
    }
}
