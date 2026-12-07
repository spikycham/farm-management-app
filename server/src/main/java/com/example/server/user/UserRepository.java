package com.example.server.user;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.server.user.model.User;
import com.example.server.user.model.dto.ResponseUser;

@Mapper
public interface UserRepository {
    @Insert("""
        <script>
        INSERT INTO users (
            id, organization_id, email, password, name, role
        )
        SELECT
            #{id}, #{organizationId}, #{email}, #{password}, #{name}, #{role}::user_role
        WHERE EXISTS (
            SELECT 1 FROM organizations WHERE id = #{organizationId}
        )
        ON CONFLICT (email) WHERE deleted_at IS NULL DO NOTHING
        </script>
    """)
    // PERF: why this returning cannot work??
    // `RETURNING id, organization_id, email, name, role, created_at`
    ResponseUser insert(User u);

    @Select("SELECT id, organization_id, email, name, role, created_at FROM users WHERE id = #{id} AND deleted_at IS NULL")
    ResponseUser selectById(String id);

    @Select("SELECT id, organization_id, email, name, role, created_at FROM users WHERE organization_id = #{organization_id} AND deleted_at IS NULL")
    List<ResponseUser> selectAllByOrganizationId(String organizationId);

    @Select("SELECT id, organization_id, email, password, name, role, created_at, deleted_at FROM users WHERE email = #{email} AND deleted_at IS NULL")
    User selectByEmail(String email);

    @Update("""
        <script>
        UPDATE users
        <set>
            <if test="organizationId != null">organization_id = #{organizationId},</if>
            <if test="email != null">email = #{email},</if>
            <if test="password != null">password = #{password},</if>
            <if test="name != null">name = #{name},</if>
            <if test="role != null">role = #{role}::user_role</if>
        </set>
        WHERE id = #{id} AND deleted_at IS NULL
        </script>
    """)
    int updateById(User user);

    @Update("UPDATE users SET deleted_at = NOW() WHERE id = #{id} AND deleted_at IS NULL")
    int deleteById(String id);
}