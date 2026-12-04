package com.example.server.organization;

import java.time.Instant;
import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.server.organization.model.Organization;

@Mapper
public interface OrganizationRepository {
  @Select("SELECT id, name, location, created_at FROM organizations WHERE id = #{id} AND deleted_at IS NULL")
  Organization selectById(String id);

  @Select("SELECT id, name, location, created_at FROM organizations WHERE deleted_at IS NULL")
  List<Organization> selectAll();

  @Insert("INSERT INTO organizations (id, name, location) VALUES (#{id}, #{name}, #{location})")
  int insert(String id, String name, String location);

  @Update("""
      <script>
      UPDATE organizations
      <set>
        <if test="name != null">name = #{name},</if>
        <if test="location != null">location = #{location}</if>
      WHERE id = #{id}
      </set>
      </script>
      """)
  int update(String id, String name, String location);

  @Update("UPDATE organizations SET deleted_at = #{deletedAt} WHERE id = #{id}")
  int delete(String id, Instant deletedAt);
}
