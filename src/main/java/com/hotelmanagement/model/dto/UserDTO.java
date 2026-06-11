package com.hotelmanagement.model.dto;

public class UserDTO {

    private Long userId;

    private String username;

    private String role;

    public UserDTO() {
    }

    public UserDTO(
            Long userId,
            String username,
            String role) {

        this.userId = userId;
        this.username = username;
        this.role = role;
    }

    // Getters & Setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}