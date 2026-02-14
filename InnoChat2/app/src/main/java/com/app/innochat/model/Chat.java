package com.app.innochat.model;
import java.util.Date;

public class Chat {
    private String id;
    private String userId;  // ID of the other user
    private String userName;
    private String lastMessage;
    private Date lastMessageTime;
    private boolean unread;
    private String profilePicUrl;

    // Constructor, getters and setters
    public Chat() {
        // Empty constructor needed for Firebase
    }

    public Chat(String id, String userId, String userName, String lastMessage,
                Date lastMessageTime, boolean unread, String profilePicUrl) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.lastMessage = lastMessage;
        this.lastMessageTime = lastMessageTime;
        this.unread = unread;
        this.profilePicUrl = profilePicUrl;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }

    public Date getLastMessageTime() {
        return lastMessageTime;
    }

    public void setLastMessageTime(Date lastMessageTime) {
        this.lastMessageTime = lastMessageTime;
    }

    public boolean isUnread() {
        return unread;
    }

    public void setUnread(boolean unread) {
        this.unread = unread;
    }

    public String getProfilePicUrl() {
        return profilePicUrl;
    }

    public void setProfilePicUrl(String profilePicUrl) {
        this.profilePicUrl = profilePicUrl;
    }
}


