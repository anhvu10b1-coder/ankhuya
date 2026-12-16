package data.dao;

import java.util.List;
import model.Conversation;
import model.Message;

/**
 * Chat giua nguoi mua va admin: gui tin, lay lich su, lay tin moi
 * (cho trang chat tu cap nhat), danh dau da doc, dem tin chua doc
 * va danh sach cuoc tro chuyen cho hop thu cua admin.
 */
public interface MessageDao {
    /** Gui 1 tin nhan, tra ve tin vua gui (kem id + thoi gian), loi thi null. */
    public Message send(int senderId, int receiverId, String content);

    /** Toan bo lich su chat giua 2 nguoi, cu nhat truoc. */
    public List<Message> findConversation(int userA, int userB);

    /** Chi cac tin co id lon hon afterId, de trang chat poll tin moi. */
    public List<Message> findNewMessages(int userA, int userB, int afterId);

    /** Danh dau cac tin senderId gui cho receiverId la da doc. */
    public void markRead(int receiverId, int senderId);

    /** Tong so tin chua doc cua 1 nguoi (hien badge tren navbar). */
    public int countUnread(int userId);

    /** Danh sach khach da nhan tin voi admin, moi nhat len dau. */
    public List<Conversation> findConversations(int adminId);
}
