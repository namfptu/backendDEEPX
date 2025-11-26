package com.example.contact.dto;

import java.time.OffsetDateTime;

public class ContactSubmissionResponse {
  private Long id;
  private String name;
  private String email;
  private String phone;
  private String note;
  private OffsetDateTime createdAt;
  private OffsetDateTime updatedAt;

  public ContactSubmissionResponse(Long id, String name, String email, String phone, String note, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.note = note;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public Long getId() { return id; }
  public String getName() { return name; }
  public String getEmail() { return email; }
  public String getPhone() { return phone; }
  public String getNote() { return note; }
  public OffsetDateTime getCreatedAt() { return createdAt; }
  public OffsetDateTime getUpdatedAt() { return updatedAt; }
}