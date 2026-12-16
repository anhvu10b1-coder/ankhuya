package model;

/**
 * 1 tin nhan chat giua nguoi mua va admin.
 * createdAt da duoc dinh dang san "HH:mm dd/MM/yyyy" o tang DAO
 * de JSP va JSON hien thi luon, khong can xu ly lai.
 */
public class Message {
    private int id;
    private int senderId;
    private int receiverId;
    private String senderName;
    private String content;
    private boolean read;
    private String createdAt;

    public Message(int id, int senderId, int receiverId, String senderName,
                   String content, boolean read, String createdAt) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.senderName = senderName;
        this.content = content;
        this.read = read;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getContent() {
        return content;
    }

    public boolean isRead() {
        return read;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
