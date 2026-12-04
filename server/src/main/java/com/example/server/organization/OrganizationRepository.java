package com.example.server.organization;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.server.organization.model.Organization;

@Mapper
public interface OrganizationRepository {
  @Select("SELECT id, name, location, created_at FROM organizations WHERE id = #{id}")
  Organization selectById(String id);

  @Select("SELECT id, name, location, created_at FROM organizations;")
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

  @Delete("DELETE FROM organizations WHERE id = #{id}")
  int delete(String id);
}
