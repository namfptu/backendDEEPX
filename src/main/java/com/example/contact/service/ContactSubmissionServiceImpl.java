package com.example.contact.service;

import com.example.contact.dto.ContactSubmissionRequest;
import com.example.contact.dto.ContactSubmissionResponse;
import com.example.contact.model.ContactSubmission;
import com.example.contact.repository.ContactSubmissionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContactSubmissionServiceImpl implements ContactSubmissionService {
  private final ContactSubmissionRepository repository;

  public ContactSubmissionServiceImpl(ContactSubmissionRepository repository) {
    this.repository = repository;
  }

  @Override
  public ContactSubmissionResponse create(ContactSubmissionRequest request) {
    ContactSubmission entity = new ContactSubmission();
    entity.setName(request.getName());
    entity.setEmail(request.getEmail());
    entity.setPhone(request.getPhone());
    entity.setNote(request.getNote());
    ContactSubmission saved = repository.save(entity);
    return toResponse(saved);
  }

  @Override
  public List<ContactSubmissionResponse> findAll() {
    return repository.findAll().stream().map(this::toResponse).toList();
  }

  @Override
  public ContactSubmissionResponse findById(Long id) {
    ContactSubmission entity = repository.findById(id).orElseThrow();
    return toResponse(entity);
  }

  @Override
  public ContactSubmissionResponse update(Long id, ContactSubmissionRequest request) {
    ContactSubmission entity = repository.findById(id).orElseThrow();
    entity.setName(request.getName());
    entity.setEmail(request.getEmail());
    entity.setPhone(request.getPhone());
    entity.setNote(request.getNote());
    ContactSubmission saved = repository.save(entity);
    return toResponse(saved);
  }

  @Override
  public void delete(Long id) {
    repository.deleteById(id);
  }

  private ContactSubmissionResponse toResponse(ContactSubmission e) {
    return new ContactSubmissionResponse(
      e.getId(),
      e.getName(),
      e.getEmail(),
      e.getPhone(),
      e.getNote(),
      e.getCreatedAt(),
      e.getUpdatedAt()
    );
  }
}