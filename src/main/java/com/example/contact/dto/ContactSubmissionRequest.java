package com.example.contact.dto;

import jakarta.validation.constraints.*;

public class ContactSubmissionRequest {
  @NotBlank
  @Size(min = 1, max = 200)
  private String name;

  @NotBlank
  @Email
  private String email;

  @NotBlank
  @Size(min = 7, max = 30)
  @Pattern(regexp = "^[0-9+()\\-\\s]{7,30}$")
  private String phone;

  @Size(max = 5000)
  private String note;

  public ContactSubmissionRequest() {}

  public String getName() { return name; }
  public String getEmail() { return email; }
  public String getPhone() { return phone; }
  public String getNote() { return note; }
  public void setName(String name) { this.name = name; }
  public void setEmail(String email) { this.email = email; }
  public void setPhone(String phone) { this.phone = phone; }
  public void setNote(String note) { this.note = note; }
}