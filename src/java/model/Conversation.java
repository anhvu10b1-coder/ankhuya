package model;

/**
 * 1 dong trong hop thu cua admin: 1 khach hang da tung nhan tin,
 * kem tin nhan cuoi cung va so tin chua doc.
 */
public class Conversation {
    private int userId;
    private String userName;
    private String lastMessage;
    private String lastTime;
    private int unreadCount;

    public Conversation(int userId, String userName, String lastMessage,
                        String lastTime, int unreadCount) {
        this.userId = userId;
        this.userName = userName;
        this.lastMessage = lastMessage;
        this.lastTime = lastTime;
        this.unreadCount = unreadCount;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public String getLastTime() {
        return lastTime;
    }

    public int getUnreadCount() {
        return unreadCount;
    }
}
