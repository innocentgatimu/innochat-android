package com.app.innochat.model;

public class UserProfile {
    private String userId;
    private String name;
    private String profilePicUrl;
    private String bio;
    private String location;
    private Date joinDate;
    private List<String> interests;
    private int followersCount;
    private int followingCount;

    // Constructor, getters and setters
    public UserProfile() {
        // Empty constructor needed for Firebase
    }

    public UserProfile(String userId, String name, String profilePicUrl, String bio,
                       String location, Date joinDate, List<String> interests,
                       int followersCount, int followingCount) {
        this.userId = userId;
        this.name = name;
        this.profilePicUrl = profilePicUrl;
        this.bio = bio;
        this.location = location;
        this.joinDate = joinDate;
        this.interests = interests;
        this.followersCount = followersCount;
        this.followingCount = followingCount;
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public AccountSettings getAccountSettings() {
        return accountSettings;
    }

    public void setAccountSettings(AccountSettings accountSettings) {
        this.accountSettings = accountSettings;
    }

    public ChatSettings getChatSettings() {
        return chatSettings;
    }

    public void setChatSettings(ChatSettings chatSettings) {
        this.chatSettings = chatSettings;
    }

    public MediaSettings getMediaSettings() {
        return mediaSettings;
    }

    public void setMediaSettings(MediaSettings mediaSettings) {
        this.mediaSettings = mediaSettings;
    }

    public GroupSettings getGroupSettings() {
        return groupSettings;
    }

    public void setGroupSettings(GroupSettings groupSettings) {
        this.groupSettings = groupSettings;
    }

    public DailyDropSettings getDailyDropSettings() {
        return dailyDropSettings;
    }

    public void setDailyDropSettings(DailyDropSettings dailyDropSettings) {
        this.dailyDropSettings = dailyDropSettings;
    }
}
