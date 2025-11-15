package com.iamnirvan.project_rs1.data.entity.core;

import com.iamnirvan.project_rs1.data.models.audit.BasicAuditing;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Entity
@Table(name = "roles", indexes = {
        @Index(name = "idx_role_name", columnList = "name")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_role_name_tenant", columnNames = {"name", "tenant_id"})
})
@SequenceGenerator(name="role_sequence", sequenceName = "role_sequence")
@Getter
@SuperBuilder()
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Role extends BasicAuditing {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "role_sequence")
    private Long id;
    @Column(nullable = false)
    private String name;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    @ToString.Exclude
    private Tenant tenant;
    @OneToMany(mappedBy = "role", fetch =  FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<User> users;
}
