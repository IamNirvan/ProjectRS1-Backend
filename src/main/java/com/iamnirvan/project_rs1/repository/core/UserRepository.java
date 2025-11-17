package com.iamnirvan.project_rs1.repository.core;

import com.iamnirvan.project_rs1.data.entity.core.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long>, JpaSpecificationExecutor<User> {
    Optional<User> findUserByEmail(String email);
    Optional<User> findUserByEmailAndIdNot(String email, Long id);
}
