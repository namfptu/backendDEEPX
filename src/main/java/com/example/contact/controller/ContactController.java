package com.example.contact.controller;

import com.example.contact.dto.ContactSubmissionRequest;
import com.example.contact.dto.ContactSubmissionResponse;
import com.example.contact.service.ContactSubmissionService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:3000")
public class ContactController {
  private final ContactSubmissionService service;

  public ContactController(ContactSubmissionService service) {
    this.service = service;
  }

  @PostMapping
  public ContactSubmissionResponse create(@Valid @RequestBody ContactSubmissionRequest request) {
    return service.create(request);
  }

  @GetMapping
  public List<ContactSubmissionResponse> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ContactSubmissionResponse get(@PathVariable Long id) {
    return service.findById(id);
  }

  @PutMapping("/{id}")
  public ContactSubmissionResponse update(@PathVariable Long id, @Valid @RequestBody ContactSubmissionRequest request) {
    return service.update(id, request);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }
}