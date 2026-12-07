package com.example.server.organization;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.server.organization.model.Organization;
import com.example.server.organization.model.dto.RequestCreateOrganization;
import com.example.server.organization.model.dto.RequestDeleteOrganization;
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

    public Organization createItem(RequestCreateOrganization req) {
        String id = RandomId.get16();
        repo.insert(id, req.name(), req.location());
        return repo.selectById(id);
    }

    public Organization updateItem(RequestUpdateOrganization req) {
        if (req.name() != null || req.location() != null) {
          repo.updateById(req.id(), req.name(), req.location());
        }
        return repo.selectById(req.id());
    }

    public void deleteItem(RequestDeleteOrganization req) {
        repo.deleteById(req.id());
    }
}
