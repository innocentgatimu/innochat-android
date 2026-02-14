package com.app.innochat.model;


public class UserSettings {
    private String userId;
    private AccountSettings accountSettings;
    private MediaSettings mediaSettings;
    private GroupSettings groupSettings;
    private DailyDropSettings dailyDropSettings;

    // Default constructor
    public UserSettings() {
    }

    // Parameterized constructor
    public UserSettings(String userId, AccountSettings accountSettings,
                        MediaSettings mediaSettings, GroupSettings groupSettings,
                        DailyDropSettings dailyDropSettings) {
        this.userId = userId;
        this.accountSettings = accountSettings;
        this.mediaSettings = mediaSettings;
        this.groupSettings = groupSettings;
        this.dailyDropSettings = dailyDropSettings;
    }

    // Getters and Setters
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

    @Override
    public String toString() {
        return "UserSettings{" +
                "userId='" + userId + '\'' +
                ", accountSettings=" + accountSettings +
                ", mediaSettings=" + mediaSettings +
                ", groupSettings=" + groupSettings +
                ", dailyDropSettings=" + dailyDropSettings +
                '}';
    }
}