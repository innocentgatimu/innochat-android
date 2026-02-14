package com.app.innochat.model;


import java.util.Date;

public class User {
    private String id;
    private String email;
    private String password;
    private String accountNumber;
    private String idFrontUri;
    private String idBackUri;
    private String facePhotoUri;
    private Date registrationDate;
    private boolean isVerified;

    // Default constructor
    public User() {
        this.registrationDate = new Date();
        this.isVerified = false;
    }

    // Constructor with essential fields
    public User(String email, String password, String accountNumber) {
        this.email = email;
        this.password = password;
        this.accountNumber = accountNumber;
        this.registrationDate = new Date();
        this.isVerified = false;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdFrontUri() {
        return idFrontUri;
    }

    public void setIdFrontUri(String idFrontUri) {
        this.idFrontUri = idFrontUri;
    }

    public String getIdBackUri() {
        return idBackUri;
    }

    public void setIdBackUri(String idBackUri) {
        this.idBackUri = idBackUri;
    }

    public String getFacePhotoUri() {
        return facePhotoUri;
    }

    public void setFacePhotoUri(String facePhotoUri) {
        this.facePhotoUri = facePhotoUri;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", isVerified=" + isVerified +
                '}';
    }
}

