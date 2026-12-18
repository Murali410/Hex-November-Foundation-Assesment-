package com.model;

import com.enums.Role;

public class User {
    private long id;
    private String userName;
    private String password;
    private Role role;
    private boolean isActive;

    public User(long id, String userName, String password, Role role, boolean isActive) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }
    public User(String userName, String password, Role role, boolean isActive) {

        this.userName = userName;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }

    public User() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                ", isActive=" + isActive +
                '}';
    }
}
