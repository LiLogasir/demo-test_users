package com.example.DemoBase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "select * from test_users where e,ail = :email", nativeQuery = true)
    Optional <User> findByEmail (String email);
}
