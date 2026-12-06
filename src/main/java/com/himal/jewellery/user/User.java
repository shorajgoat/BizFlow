package com.himal.jewellery.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name="users")
public class User {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
@Column(nullable=false)
private String fullname;
@Column(nullable=false,unique=true)
private String username;
@Column(nullable=false)
private String password;
@Column(nullable=false)
private String role;
@Column(nullable=false)
private boolean active = true;
@Column(nullable=false, updatable=false)
private LocalDateTime createdAt;
@jakarta.persistence.PrePersist
public void onCreate() {
    this.createdAt = LocalDateTime.now();
}

public User() {
	
}
public User(String fullname, String username, String password, String role) {
	
	this.fullname = fullname;
	this.username = username;
	this.password = password;
	this.role = role;
}

public Long getId() {
	return id;
}
public String getFullname() {
	return fullname;
}
public void setFullname(String fullname) {
	this.fullname = fullname;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public boolean isActive() { return active; }
public void setActive(boolean active) { this.active = active; }
public LocalDateTime getCreatedAt() { return createdAt; }



}
