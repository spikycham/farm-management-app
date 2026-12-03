package com.example.server.organization;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrganizationService {
  private final OrganizationRepository repo;

  public OrganizationService(OrganizationRepository repo) {
    this.repo = repo;
  }

  public List<Organization> readList() {
    return repo.selectAll();
  }
}
