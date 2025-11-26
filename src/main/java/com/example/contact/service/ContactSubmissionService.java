package com.example.contact.service;

import com.example.contact.dto.ContactSubmissionRequest;
import com.example.contact.dto.ContactSubmissionResponse;
import java.util.List;

public interface ContactSubmissionService {
  ContactSubmissionResponse create(ContactSubmissionRequest request);
  List<ContactSubmissionResponse> findAll();
  ContactSubmissionResponse findById(Long id);
  ContactSubmissionResponse update(Long id, ContactSubmissionRequest request);
  void delete(Long id);
}