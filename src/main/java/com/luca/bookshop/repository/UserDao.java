package com.luca.bookshop.repository;

import com.luca.bookshop.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserDao extends JpaRepository<Users, Long> {

    Users findByUsername(String username);

    boolean existsByUsername(String username);
}
