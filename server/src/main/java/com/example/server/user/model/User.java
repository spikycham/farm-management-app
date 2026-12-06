package com.example.server.user.model;

import java.time.Instant;

public class User {
  private String id;
  private String organizationId;
  private String email;
  private String passwordHash;
  private String name;
  private UserRole role;
  private Instant createdAt;
  private Instant deletedAt;

  public User(
    String id,
    String organizationId,
    String email,
    String passwordHash,
    String name,
    UserRole role,
    Instant createdAt,
    Instant deletedAt
  ) {
    this.id = id;
    this.organizationId = organizationId;
    this.email = email;
    this.passwordHash = passwordHash;
    this.name = name;
    this.role = role;
    this.createdAt = createdAt;
    this.deletedAt = deletedAt;
  }

  public String getId() {
    return id;
  }

  public String getOrganizationId() {
    return organizationId;
  }

  public String getEmail() {
    return email;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public String getName() {
    return name;
  }

  public UserRole getRole() {
    return role;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getDeletedAt() {
    return deletedAt;
  }

  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }
}
