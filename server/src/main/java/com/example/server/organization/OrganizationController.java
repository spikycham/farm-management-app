package com.example.server.organization;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.server.organization.model.Organization;
import com.example.server.organization.model.dto.RequestCreateOrganization;
import com.example.server.organization.model.dto.RequestDeleteOrganization;
import com.example.server.organization.model.dto.RequestUpdateOrganization;
import com.example.server.organization.model.dto.ResponseOrganization;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/api/organization")
public class OrganizationController {
    public final OrganizationService serv;

    public OrganizationController(OrganizationService serv) {
        this.serv = serv;
    }

    @GetMapping("/list")
    public ResponseEntity<List<Organization>> getList() {
        // TODO: including the number of farms, farmers.
        return ResponseEntity.ok(serv.readList());
    }

    @PostMapping
    public ResponseEntity<ResponseOrganization> postItem(@Valid @RequestBody RequestCreateOrganization req) {
        var org = serv.createItem(req);
        var res = new ResponseOrganization(
          org.getId(),
          org.getName(),
          org.getLocation(),
          org.getCreatedAt()
        );
        return ResponseEntity.created(null).body(res);
    }

    @PatchMapping
    public ResponseEntity<ResponseOrganization> patchItem(@Valid @RequestBody RequestUpdateOrganization req) {
        var org = serv.updateItem(req);
        var res = new ResponseOrganization(
          org.getId(),
          org.getName(),
          org.getLocation(),
          org.getCreatedAt()
        );
        return ResponseEntity.ok(res);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteItem(@Valid @RequestBody RequestDeleteOrganization req) {
        serv.deleteItem(req);
        return ResponseEntity.noContent().build();
    }
}
