package com.iamnirvan.project_rs1.repository.core;

import com.iamnirvan.project_rs1.data.entity.core.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantRepository extends JpaRepository<Tenant,Long> {
}
