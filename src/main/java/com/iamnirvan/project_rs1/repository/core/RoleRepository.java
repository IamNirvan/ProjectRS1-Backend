package com.iamnirvan.project_rs1.repository.core;

import com.iamnirvan.project_rs1.data.entity.core.Role;
import com.iamnirvan.project_rs1.data.entity.core.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {
}
