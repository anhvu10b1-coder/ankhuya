package controller;

import data.dao.Database;
import data.dao.ProductDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Product;

/**
 * Trang quan ly mon an cho admin (/products, AuthFilter chi cho admin vao):
 * - Dat lai so luong ton kho: de 0 thi khach thay nhan "Het mon" va khong dat duoc,
 *   nhap so moi khi co hang lai.
 * - Bat/tat ban: tat thi mon an khoi trang khach (van giu trong he thong).
 * - Xoa han mon: mon da co trong don hang se bi khoa ngoai chan,
 *   khi do bao admin tat ban thay vi xoa de giu lich su don.
 */
@WebServlet(name = "ManageProductServlet", urlPatterns = {"/products"})
public class ManageProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("title", "Quản lý món ăn — Ăn Khuya");
        request.setAttribute("lstProduct", Database.getProductDao().findAll());
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("product_message", request.getSession().getAttribute("product_message"));
        request.getSession().removeAttribute("product_message");
        request.setAttribute("product_error", request.getSession().getAttribute("product_error"));
        request.getSession().removeAttribute("product_error");
        request.getRequestDispatcher("/views/products.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        int id = parseInt(request.getParameter("productId"), -1);
        ProductDao dao = Database.getProductDao();
        Product product = id > 0 ? dao.findById(id) : null;

        if (product == null) {
            request.getSession().setAttribute("product_error", "Không tìm thấy món ăn.");
        } else if ("quantity".equals(action)) {
            int quantity = parseInt(request.getParameter("quantity"), -1);
            if (quantity < 0 || quantity > 1_000_000) {
                request.getSession().setAttribute("product_error",
                        "Số lượng tồn kho của \"" + product.getName() + "\" phải là số nguyên >= 0.");
            } else if (dao.updateQuantity(id, quantity)) {
                request.getSession().setAttribute("product_message", quantity == 0
                        ? "Đã báo hết món \"" + product.getName() + "\", khách sẽ thấy nhãn Hết món."
                        : "Đã cập nhật tồn kho \"" + product.getName() + "\" còn " + quantity + " phần.");
            } else {
                request.getSession().setAttribute("product_error", "Không cập nhật được tồn kho, thử lại sau.");
            }
        } else if ("status".equals(action)) {
            boolean status = "true".equals(request.getParameter("status"));
            if (dao.updateStatus(id, status)) {
                request.getSession().setAttribute("product_message", status
                        ? "Đã mở bán lại món \"" + product.getName() + "\"."
                        : "Đã ẩn món \"" + product.getName() + "\", khách không còn thấy món này.");
            } else {
                request.getSession().setAttribute("product_error", "Không cập nhật được trạng thái, thử lại sau.");
            }
        } else if ("delete".equals(action)) {
            if (dao.delete(id)) {
                request.getSession().setAttribute("product_message", "Đã xóa món \"" + product.getName() + "\".");
            } else {
                request.getSession().setAttribute("product_error",
                        "Không xóa được món \"" + product.getName() + "\" vì món này đã có trong đơn hàng. "
                        + "Bạn hãy chuyển trạng thái sang \"Đã ẩn\" để khách không thấy nữa mà vẫn giữ lịch sử đơn.");
            }
        }
        response.sendRedirect("products");
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception ex) {
            return defaultValue;
        }
    }

    @Override
    public String getServletInfo() {
        return "Quản lý món ăn";
    }
}
