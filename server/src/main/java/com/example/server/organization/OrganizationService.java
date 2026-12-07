package com.example.server.organization;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.server.organization.model.Organization;
import com.example.server.organization.model.dto.RequestCreateOrganization;
import com.example.server.organization.model.dto.RequestUpdateOrganization;
import com.example.server.utils.RandomId;

@Service
public class OrganizationService {
    private final OrganizationRepository repo;

    public OrganizationService(OrganizationRepository repo) {
        this.repo = repo;
    }

    public List<Organization> readList() {
        return repo.selectAll();
    }

    public Organization createItem(RequestCreateOrganization body) {
        String id = RandomId.get16();
        repo.insert(id, body.name(), body.location());
        return repo.selectById(id);
    }

    public Organization updateItem(String oid, RequestUpdateOrganization body) {
        if (body.name() != null || body.location() != null) {
          repo.updateById(oid, body.name(), body.location());
        }
        return repo.selectById(oid);
    }

    public void deleteItem(String oid) {
        repo.deleteById(oid);
    }
}
