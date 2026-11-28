package com.example.backend.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(
		name = "users",
		uniqueConstraints = @UniqueConstraint(name = "uk_users_email", columnNames = "email")
)
// Entity class: represents app user data in the database
public class AppUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 320)
	private String email;

	@Column(name = "password_hash", nullable = false, length = 255)
	private String passwordHash;

	@Column(name = "display_name", nullable = false, length = 100)
	private String displayName;

	@Column(name = "avatar_url", length = 2048)
	private String avatarUrl;

	@Column(name = "avatar_object_key", length = 512)
	private String avatarObjectKey;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private UserRole role = UserRole.USER;

	@Column(nullable = false)
	private boolean enabled = true;

	@Column(name = "email_verified", nullable = false)
	private boolean emailVerified;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	@Column(name = "updated_at", nullable = false)
	private Instant updatedAt;

	@Version
	@Column(nullable = false)
	private long version;

	// Constructor: creates app user and initializes its data
	protected AppUser() {
	}

	// Constructor: creates app user and initializes its data
	public AppUser(String email, String passwordHash, String displayName) {
		this.email = email;
		this.passwordHash = passwordHash;
		this.displayName = displayName;
	}

	@PrePersist
	// Method: handles on create
	void onCreate() {
		Instant now = Instant.now();
		createdAt = now;
		updatedAt = now;
	}

	@PreUpdate
	// Method: handles on update
	void onUpdate() {
		updatedAt = Instant.now();
	}

	// Getter method: returns the id
	public Long getId() {
		return id;
	}

	// Getter method: returns the email
	public String getEmail() {
		return email;
	}

	@JsonIgnore
	// Getter method: returns the password hash
	public String getPasswordHash() {
		return passwordHash;
	}

	// Getter method: returns the display name
	public String getDisplayName() {
		return displayName;
	}

	// Getter method: returns the avatar url
	public String getAvatarUrl() {
		return avatarUrl;
	}

	// Setter method: updates the avatar url
	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}

	@JsonIgnore
	// Getter method: returns the avatar object key
	public String getAvatarObjectKey() {
		return avatarObjectKey;
	}

	// Setter method: updates the avatar object key
	public void setAvatarObjectKey(String avatarObjectKey) {
		this.avatarObjectKey = avatarObjectKey;
	}

	// Getter method: returns the role
	public UserRole getRole() {
		return role;
	}

	// Setter method: updates the role
	public void setRole(UserRole role) {
		this.role = role;
	}

	// Boolean method: checks whether enabled
	public boolean isEnabled() {
		return enabled;
	}

	// Setter method: updates the enabled
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	// Boolean method: checks whether email verified
	public boolean isEmailVerified() {
		return emailVerified;
	}

	// Getter method: returns the created at
	public Instant getCreatedAt() {
		return createdAt;
	}

	// Getter method: returns the updated at
	public Instant getUpdatedAt() {
		return updatedAt;
	}

	// Getter method: returns the version
	public long getVersion() {
		return version;
	}
}
