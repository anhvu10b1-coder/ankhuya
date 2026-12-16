package data.impl;

import data.dao.MessageDao;
import data.driver.MySQLDriver;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Conversation;
import model.Message;

/**
 * Chat nguoi mua <-> admin. Moi tin nhan la 1 dong trong bang messages:
 * sender_id gui, receiver_id nhan, is_read = 0 la chua doc.
 * Thoi gian duoc dinh dang san bang date_format de JSP hien thi luon.
 * Luu y: moi ham tu mo ket noi va dong lai bang try-with-resources,
 * vi trang chat goi server moi 3 giay, khong dong ket noi se lam
 * MySQL het ket noi (Too many connections) sau vai phut.
 */
public class MessageImpl implements MessageDao {

    private static final String SELECT_MESSAGE =
            "select m.id, m.sender_id, m.receiver_id, u.name as sender_name, "
            + "m.content, m.is_read, "
            + "date_format(m.created_at, '%H:%i - %d/%m/%Y') as time_text "
            + "from messages m join users u on u.id = m.sender_id ";

    private static final String WHERE_PAIR =
            "where ((m.sender_id = ? and m.receiver_id = ?) "
            + "or (m.sender_id = ? and m.receiver_id = ?)) ";

    @Override
    public Message send(int senderId, int receiverId, String content) {
        String sql = "insert into messages(sender_id, receiver_id, content) values(?, ?, ?)";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return null;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                sttm.setInt(1, senderId);
                sttm.setInt(2, receiverId);
                sttm.setString(3, content);
                sttm.executeUpdate();
                try (ResultSet keys = sttm.getGeneratedKeys()) {
                    if (keys.next()) {
                        return findById(con, keys.getInt(1));
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(MessageImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    private Message findById(Connection con, int id) throws SQLException {
        try (PreparedStatement sttm = con.prepareStatement(SELECT_MESSAGE + "where m.id = ?")) {
            sttm.setInt(1, id);
            try (ResultSet rs = sttm.executeQuery()) {
                if (rs.next()) {
                    return mapMessage(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Message> findConversation(int userA, int userB) {
        return queryMessages(userA, userB, 0);
    }

    @Override
    public List<Message> findNewMessages(int userA, int userB, int afterId) {
        return queryMessages(userA, userB, afterId);
    }

    private List<Message> queryMessages(int userA, int userB, int afterId) {
        List<Message> list = new ArrayList<>();
        String sql = SELECT_MESSAGE + WHERE_PAIR + "and m.id > ? order by m.id asc";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return list;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, userA);
                sttm.setInt(2, userB);
                sttm.setInt(3, userB);
                sttm.setInt(4, userA);
                sttm.setInt(5, afterId);
                try (ResultSet rs = sttm.executeQuery()) {
                    while (rs.next()) {
                        list.add(mapMessage(rs));
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(MessageImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return list;
    }

    private Message mapMessage(ResultSet rs) throws SQLException {
        return new Message(
                rs.getInt("id"),
                rs.getInt("sender_id"),
                rs.getInt("receiver_id"),
                rs.getString("sender_name"),
                rs.getString("content"),
                rs.getInt("is_read") == 1,
                rs.getString("time_text"));
    }

    @Override
    public void markRead(int receiverId, int senderId) {
        String sql = "update messages set is_read = 1 "
                + "where receiver_id = ? and sender_id = ? and is_read = 0";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, receiverId);
                sttm.setInt(2, senderId);
                sttm.executeUpdate();
            }
        } catch (SQLException ex) {
            System.getLogger(MessageImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public int countUnread(int userId) {
        String sql = "select count(*) as total from messages where receiver_id = ? and is_read = 0";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return 0;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setInt(1, userId);
                try (ResultSet rs = sttm.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("total");
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(MessageImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0;
    }

    @Override
    public List<Conversation> findConversations(int adminId) {
        List<Conversation> list = new ArrayList<>();
        // Moi khach 1 dong: tin nhan moi nhat giua khach do voi admin
        // + so tin khach gui ma admin chua doc. Moi nhat len dau.
        // Viet bang truy van con trong SELECT thay vi JOIN ... ON (subquery)
        // vi TiDB Cloud khong chay duoc dang JOIN do, hop thu se trong tron
        // du van dem dung so tin chua doc.
        String pair = "(sender_id = u.id and receiver_id = ?) "
                + "or (sender_id = ? and receiver_id = u.id)";
        String sql = "select * from ("
                + "select u.id as user_id, u.name as user_name, "
                + "(select content from messages where " + pair
                + " order by id desc limit 1) as last_message, "
                + "(select date_format(created_at, '%H:%i - %d/%m/%Y') "
                + " from messages where " + pair
                + " order by id desc limit 1) as last_time, "
                + "(select count(*) from messages "
                + " where sender_id = u.id and receiver_id = ? and is_read = 0) as unread, "
                + "(select max(id) from messages where " + pair + ") as last_id "
                + "from users u where u.role <> 'admin'"
                + ") t where t.last_id is not null order by t.last_id desc";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return list;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                for (int i = 1; i <= 7; i++) {
                    sttm.setInt(i, adminId);
                }
                try (ResultSet rs = sttm.executeQuery()) {
                    while (rs.next()) {
                        list.add(new Conversation(
                                rs.getInt("user_id"),
                                rs.getString("user_name"),
                                rs.getString("last_message"),
                                rs.getString("last_time"),
                                rs.getInt("unread")));
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(MessageImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return list;
    }
}
