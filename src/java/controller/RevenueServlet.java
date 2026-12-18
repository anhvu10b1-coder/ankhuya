package controller;

import data.dao.Database;
import data.dao.OrderDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Order;
import model.TopProduct;

/** Trang doanh thu cho admin: tong doanh thu, so don, theo ngay/danh muc/mon chay.
 *  POST /revenue: admin doi trang thai don hang ("Mới" <-> "Hoàn thành")
 *  ngay trong bang Don hang gan day, xong quay lai trang doanh thu. */
@WebServlet(name = "RevenueServlet", urlPatterns = {"/revenue"})
public class RevenueServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        OrderDao orderDao = Database.getOrderDao();

        double totalRevenue = orderDao.getTotalRevenue();
        int orderCount = orderDao.getOrderCount();
        double revenueToday = orderDao.getRevenueToday();
        List<TopProduct> topProducts = orderDao.getTopProducts(5);

        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("totalRevenue", totalRevenue);
        request.setAttribute("orderCount", orderCount);
        request.setAttribute("revenueToday", revenueToday);
        request.setAttribute("revenueByDay", orderDao.getRevenueByDate());
        request.setAttribute("revenueByCategory", orderDao.getRevenueByCategory());
        request.setAttribute("topProducts", topProducts);
        request.setAttribute("bestSeller", topProducts.isEmpty() ? null : topProducts.get(0));
        request.setAttribute("lstOrder", orderDao.findAll());
        request.setAttribute("paymentError", "1".equals(request.getParameter("paymentError")));
        request.setAttribute("title", "Doanh thu — Ăn Khuya");
        request.getRequestDispatcher("/views/revenue.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String status = request.getParameter("status");
        String paymentStatus = request.getParameter("paymentStatus");
        int orderId = parseInt(request.getParameter("orderId"), -1);
        boolean paymentFailed = false;
        // Chi nhan cac trang thai co san, tranh ghi chuoi la vao database
        if (orderId > 0 && ("Mới".equals(status) || "Đã nhận".equals(status) || "Hoàn thành".equals(status))) {
            Database.getOrderDao().updateStatus(orderId, status);
        }
        if (orderId > 0 && ("Chưa thanh toán".equals(paymentStatus)
                || "Đã thanh toán".equals(paymentStatus))) {
            paymentFailed = !Database.getOrderDao().updatePaymentStatus(orderId, paymentStatus);
        }
        String target = request.getContextPath() + "/revenue"
                + (paymentFailed ? "?paymentError=1" : "");
        response.sendRedirect(target);
    }

    private int parseInt(String value, int fallback) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }
}
