package filter;

import data.dao.Database;
import data.utils.CartUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.User;

/**
 * Only logged-in users may view the products (/home), the cart (/cart)
 * and chat (/chat, /chat/send, /chat/messages); adding/managing products
 * (/addproduct, /products) and revenue (/revenue) are admin only.
 * Anyone else is sent to the login page. Also exposes the cart size to the
 * navbar as request attribute "cartCount" and the unread chat count as
 * "unreadCount" (badge next to the chat link).
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/home", "/cart", "/addproduct", "/products", "/myorders", "/checkout", "/order_success", "/revenue", "/chat", "/chat/send", "/chat/messages"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        if ((request.getServletPath().equals("/addproduct") || request.getServletPath().equals("/products") || request.getServletPath().equals("/revenue")) && !"admin".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/home"); // admin only
            return;
        }
        request.setAttribute("cartCount", CartUtils.getCartCount(session));
        request.setAttribute("unreadCount", Database.getMessageDao().countUnread(user.getId()));
        chain.doFilter(req, res);
    }
}
