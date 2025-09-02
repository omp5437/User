package com.omprakash.taskmanager.auth.repository;

import com.omprakash.taskmanager.auth.entity.RefreshToken;
import com.omprakash.taskmanager.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {
    public RefreshToken findByToken(String token);
    public RefreshToken findByUser(User user);

}
