package com.example.server.organization;

import java.time.Instant;

public class Organization {
  private String id;
  private String name;
  private Instant createdAt;

  public Organization(String id, String name, Instant createdAt) {
    this.id = id;
    this.name = name;
    this.createdAt = createdAt;
  }

  public String getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setCreatedAt(Instant createdAt) {
    this.createdAt = createdAt;
  }
}
