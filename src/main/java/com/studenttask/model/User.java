package com.studenttask.model;

import java.sql.Timestamp;

/**
 * Model representing a system user. Roles: STUDENT, ADVISOR, ADMIN.
 */
public class User {
	private int userId;
	private String fullName;
	private String universityEmail;
	private String passwordHash;
	private String role;
	private boolean isActive;
	private Timestamp createdAt;
	private Timestamp updatedAt;

	public User() {
	}

	public User(int userId, String fullName, String universityEmail, String passwordHash, String role, boolean isActive,
			Timestamp createdAt, Timestamp updatedAt) {
		this.userId = userId;
		this.fullName = fullName;
		this.universityEmail = universityEmail;
		this.passwordHash = passwordHash;
		this.role = role;
		this.isActive = isActive;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getUniversityEmail() {
		return universityEmail;
	}

	public void setUniversityEmail(String email) {
		this.universityEmail = email;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String hash) {
		this.passwordHash = hash;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean active) {
		this.isActive = active;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp t) {
		this.createdAt = t;
	}

	public Timestamp getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Timestamp t) {
		this.updatedAt = t;
	}
}
