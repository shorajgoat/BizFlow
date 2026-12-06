package com.himal.jewellery.user;

import java.time.LocalDateTime;

public class UserResponseDto {
    private Long id;
    private String fullName;
    private String username;
    private String role;
    private boolean active;
    private LocalDateTime createdAt;

    public UserResponseDto(User user) {
        this.id = user.getId();
        this.fullName = user.getFullname();
        this.username = user.getUsername();
        this.role = user.getRole();
        this.active = user.isActive();
        this.createdAt = user.getCreatedAt();
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
