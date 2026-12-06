package com.example.server.auth;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import com.example.server.auth.model.AuthSession;

@Mapper 
public interface AuthRepository {
    @Insert("INSERT INTO sessions (id, user_id) VALUES (#{id}, #{userId})")
    void insert(AuthSession s);

    @Update("UPDATE sessions SET expired_at = NOW()")
    void deactivate(String id);

    @Update("SELECT id, user_id, created_at, expired_at FROM sessions WHERE id = #{id}")
    AuthSession selectById(String id);

    // PERF: update session for plusing 1 hour to the `expired_at` for keeping user sessions alive.
}
