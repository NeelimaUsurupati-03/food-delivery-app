package com.food.Model;

import java.sql.Date;

public class User {

    private int userID;
    private String userName;
    private String password;
    private String email;
    private String address;
    private String role;
    private Date createdDate;
    private Date lastLoginDate;

    public User() {
    	
    }

    // Constructor for registration - userID, createdDate, lastLoginDate are set by the DB
    public User(String userName, String password, String email, String address, String role) {
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.address = address;
        this.role = role;
    }

    // Full constructor - used when reading a row back from the database
    public User(int userID, String userName, String password, String email, String address,
                 String role, Date createdDate, Date lastLoginDate) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.address = address;
        this.role = role;
        this.createdDate = createdDate;
        this.lastLoginDate = lastLoginDate;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(Date lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    @Override
    public String toString() {
        return "User [userID=" + userID + ", userName=" + userName + ", email=" + email
                + ", address=" + address + ", role=" + role
                + ", createdDate=" + createdDate + ", lastLoginDate=" + lastLoginDate + "]";
    }
}