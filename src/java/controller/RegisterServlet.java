package controller;

import data.dao.Database;
import data.dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.regex.Pattern;

/**
 * Account registration. New accounts get role "user" and are stored the same
 * way LoginServlet/UserImpl expect them (password compared as-is).
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE = Pattern.compile("^[0-9]{9,11}$");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("user") != null) {
            response.sendRedirect("home");
            return;
        }
        request.setAttribute("title", "Đăng ký — Ăn Khuya");
        request.getRequestDispatcher("/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = trim(request.getParameter("name"));
        String email = trim(request.getParameter("email"));
        String phone = trim(request.getParameter("phone"));
        String password = request.getParameter("password");
        String confirm = request.getParameter("confirm");
        if (password == null) password = "";

        String error = null;
        UserDao dao = Database.getUserDao();
        if (name.length() < 2 || name.length() > 100) {
            error = "Họ tên phải từ 2 - 100 ký tự.";
        } else if (!EMAIL.matcher(email).matches() || email.length() > 100) {
            error = "Email không hợp lệ.";
        } else if (!PHONE.matcher(phone).matches()) {
            error = "Số điện thoại phải có 9 - 11 chữ số.";
        } else if (password.length() < 6) {
            error = "Mật khẩu phải có ít nhất 6 ký tự.";
        } else if (!password.equals(confirm)) {
            error = "Mật khẩu xác nhận không khớp.";
        } else if (dao.existsEmail(email)) {
            error = "Email này đã được đăng ký.";
        } else if (dao.existsPhone(phone)) {
            error = "Số điện thoại này đã được đăng ký.";
        } else if (!dao.insert(name, email, phone, password, "user")) {
            error = "Đăng ký thất bại, vui lòng thử lại.";
        }

        if (error != null) {
            request.setAttribute("error_register", error);
            request.setAttribute("reg_name", name);
            request.setAttribute("reg_email", email);
            request.setAttribute("reg_phone", phone);
            request.setAttribute("title", "Đăng ký — Ăn Khuya");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            return;
        }
        request.getSession().removeAttribute("error_login");
        request.getSession().setAttribute("success_register", "Đăng ký thành công! Vui lòng đăng nhập.");
        response.sendRedirect("login");
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Register";
    }
}
