package com.app.innochat.model;
public class AccountSettings {
    private boolean privateAccount;
    private boolean twoFactorAuth;
    private String email;
    private String phoneNumber;
    private boolean emailNotifications;
    private boolean pushNotifications;
    private String language;
    private String theme;

    // Constructor, getters and setters
    public AccountSettings() {
        // Empty constructor needed for Firebase
    }

    public AccountSettings(boolean privateAccount, boolean twoFactorAuth, String email,
                           String phoneNumber, boolean emailNotifications,
                           boolean pushNotifications, String language, String theme) {
        this.privateAccount = privateAccount;
        this.twoFactorAuth = twoFactorAuth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.emailNotifications = emailNotifications;
        this.pushNotifications = pushNotifications;
        this.language = language;
        this.theme = theme;
    }

    // Getters and setters
    public boolean isPrivateAccount() {
        return privateAccount;
    }

    public void setPrivateAccount(boolean privateAccount) {
        this.privateAccount = privateAccount;
    }

    public boolean isTwoFactorAuth() {
        return twoFactorAuth;
    }

    public void setTwoFactorAuth(boolean twoFactorAuth) {
        this.twoFactorAuth = twoFactorAuth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isEmailNotifications() {
        return emailNotifications;
    }

    public void setEmailNotifications(boolean emailNotifications) {
        this.emailNotifications = emailNotifications;
    }

    public boolean isPushNotifications() {
        return pushNotifications;
    }

    public void setPushNotifications(boolean pushNotifications) {
        this.pushNotifications = pushNotifications;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
}

