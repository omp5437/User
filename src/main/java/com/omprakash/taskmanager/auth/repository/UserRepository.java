package com.omprakash.taskmanager.auth.repository;

import com.omprakash.taskmanager.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    public User findUserByUsername(String userName);

    public User findUserByEmail(String email);
}
