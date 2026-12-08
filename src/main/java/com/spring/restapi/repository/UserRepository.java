package com.spring.restapi.repository;
import com.spring.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByName(String name);
    Optional<User> findByname(String name);
    List<User> findByFullName(String fullName);
    Optional<User> findBynameAndPassword(String name, String password);
}
