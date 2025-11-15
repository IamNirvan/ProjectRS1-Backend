package com.iamnirvan.project_rs1.data.entity.core;

import com.iamnirvan.project_rs1.data.models.audit.BasicAuditing;
import com.iamnirvan.project_rs1.data.entity.guestbook.Guest;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Entity
@Table(name = "tenants", indexes = {
        @Index(name = "idx_tenant_name", columnList = "name")
})
@SequenceGenerator(name="tenant_sequence", sequenceName = "tenant_sequence")
@Getter
@SuperBuilder()
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Tenant extends BasicAuditing {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tenant_sequence")
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    @OneToMany(mappedBy = "tenant", fetch =  FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<Role> roles;
    @OneToMany(mappedBy = "tenant", fetch =  FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<User> users;
    @OneToMany(mappedBy = "tenant", fetch =  FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<Guest> guests;
}
