package com.example.server.organization;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/organization")
public class OrganizationController {
  public final OrganizationService serv;

  public OrganizationController(OrganizationService serv) {
    this.serv = serv;
  }

  @GetMapping("/list")
  @ResponseBody
  public List<Organization> getList() {
    // TODO: including the number of farms, farmers.
    return serv.readList();
  }
}
