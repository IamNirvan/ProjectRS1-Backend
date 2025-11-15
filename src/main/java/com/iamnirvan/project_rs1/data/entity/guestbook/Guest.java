package com.iamnirvan.project_rs1.data.entity.guestbook;

import com.iamnirvan.project_rs1.data.models.audit.AuditingWithActor;
import com.iamnirvan.project_rs1.data.entity.core.Tenant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "guests", indexes = {
        @Index(name = "idx_guest_name_tenant", columnList = "name, tenant_id"),
        @Index(name = "idx_guest_email_tenant", columnList = "email, tenant_id"),
        @Index(name = "idx_guest_phone_tenant", columnList = "phone, tenant_id")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_guest_email_tenant", columnNames = {"email", "tenant_id"}),
        @UniqueConstraint(name = "uk_guest_phone_tenant", columnNames = {"phone", "tenant_id"})
})
@SequenceGenerator(name="guest_sequence", sequenceName = "guest_sequence")
@Getter
@SuperBuilder()
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Guest extends AuditingWithActor {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "guest_sequence")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    private Tenant tenant;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String phone;
    private String notes;
}
