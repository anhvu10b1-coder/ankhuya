package controller;

import data.dao.Database;
import data.dao.MessageDao;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Message;
import model.User;

/**
 * Chat giua nguoi mua va admin.
 * - GET  /chat            : nguoi mua mo cuoc chat voi quan;
 *                           admin mo hop thu (danh sach khach da nhan tin),
 *                           them ?with=<id khach> de mo cuoc chat voi khach do.
 * - POST /chat/send       : gui 1 tin nhan (with, content), tra JSON tin vua gui.
 * - GET  /chat/messages   : lay tin moi hon after=<id> dang JSON,
 *                           trang chat goi moi 3 giay de tu cap nhat.
 * Nguoi mua chi chat duoc voi admin; admin chat duoc voi tung khach.
 * Ca 3 duong dan deu phai dang nhap (AuthFilter chan).
 */
@WebServlet(name = "ChatServlet", urlPatterns = {"/chat", "/chat/send", "/chat/messages"})
public class ChatServlet extends HttpServlet {

    private static final int MAX_CONTENT_LENGTH = 1000;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        User me = currentUser(request);
        if (me == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        if ("/chat/messages".equals(request.getServletPath())) {
            pollMessages(request, response, me);
            return;
        }
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("hideChatFloat", true);
        if (isAdmin(me) && request.getParameter("with") == null) {
            // Admin: hop thu gom tat ca khach da nhan tin
            request.setAttribute("title", "Tin nhắn khách — Ăn Khuya");
            request.setAttribute("conversations",
                    Database.getMessageDao().findConversations(me.getId()));
            request.getRequestDispatcher("/views/chat_inbox.jsp").forward(request, response);
            return;
        }
        User partner = resolvePartner(request, me);
        if (partner == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        MessageDao messageDao = Database.getMessageDao();
        messageDao.markRead(me.getId(), partner.getId());
        request.setAttribute("title", "Chat — Ăn Khuya");
        request.setAttribute("partner", partner);
        request.setAttribute("messages", messageDao.findConversation(me.getId(), partner.getId()));
        request.setAttribute("myId", me.getId());
        request.setAttribute("isAdmin", isAdmin(me));
        request.getRequestDispatcher("/views/chat.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        User me = currentUser(request);
        User partner = me == null ? null : resolvePartner(request, me);
        String content = request.getParameter("content");
        content = content == null ? "" : content.trim();
        if (content.length() > MAX_CONTENT_LENGTH) {
            content = content.substring(0, MAX_CONTENT_LENGTH);
        }
        if (me == null || partner == null || content.isEmpty()) {
            writeJson(response, HttpServletResponse.SC_BAD_REQUEST, "{\"ok\":false}");
            return;
        }
        Message sent = Database.getMessageDao().send(me.getId(), partner.getId(), content);
        if (sent == null) {
            writeJson(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "{\"ok\":false}");
            return;
        }
        writeJson(response, HttpServletResponse.SC_OK, messageToJson(sent));
    }

    /** Tra JSON cac tin moi hon after, dong thoi danh dau da doc. */
    private void pollMessages(HttpServletRequest request, HttpServletResponse response, User me)
            throws IOException {
        User partner = resolvePartner(request, me);
        if (partner == null) {
            writeJson(response, HttpServletResponse.SC_BAD_REQUEST, "[]");
            return;
        }
        int afterId = parseInt(request.getParameter("after"), 0);
        MessageDao messageDao = Database.getMessageDao();
        messageDao.markRead(me.getId(), partner.getId());
        List<Message> news = messageDao.findNewMessages(me.getId(), partner.getId(), afterId);
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < news.size(); i++) {
            if (i > 0) {
                json.append(',');
            }
            json.append(messageToJson(news.get(i)));
        }
        json.append(']');
        writeJson(response, HttpServletResponse.SC_OK, json.toString());
    }

    /**
     * Nguoi dang chat cung: nguoi mua luon chat voi admin cua quan,
     * admin chat voi khach co id o tham so with. Sai quy tac thi null.
     */
    private User resolvePartner(HttpServletRequest request, User me) {
        if (!isAdmin(me)) {
            return Database.getUserDao().findAdmin();
        }
        int partnerId = parseInt(request.getParameter("with"), -1);
        if (partnerId <= 0 || partnerId == me.getId()) {
            return null;
        }
        User partner = Database.getUserDao().findById(partnerId);
        if (partner == null || isAdmin(partner)) {
            return null;
        }
        return partner;
    }

    private User currentUser(HttpServletRequest request) {
        Object user = request.getSession().getAttribute("user");
        return user instanceof User ? (User) user : null;
    }

    private boolean isAdmin(User user) {
        return user != null && "admin".equals(user.getRole());
    }

    private int parseInt(String value, int fallback) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }

    private void writeJson(HttpServletResponse response, int status, String json) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.print(json);
        }
    }

    private String messageToJson(Message message) {
        return "{\"id\":" + message.getId()
                + ",\"senderId\":" + message.getSenderId()
                + ",\"senderName\":\"" + escapeJson(message.getSenderName()) + "\""
                + ",\"content\":\"" + escapeJson(message.getContent()) + "\""
                + ",\"time\":\"" + escapeJson(message.getCreatedAt()) + "\"}";
    }

    private String escapeJson(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }
}
