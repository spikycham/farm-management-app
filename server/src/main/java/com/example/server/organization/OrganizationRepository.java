package com.example.server.organization;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrganizationRepository {
  @Select("SELECT id, name, created_at FROM organizations;")
  List<Organization> selectAll();
}
