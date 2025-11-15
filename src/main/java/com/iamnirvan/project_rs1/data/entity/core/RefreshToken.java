package com.iamnirvan.project_rs1.data.entity.core;

import com.iamnirvan.project_rs1.data.models.audit.BasicAuditing;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@SequenceGenerator(name="refresh_token_sequence", sequenceName = "refresh_token_sequence")
@Getter
@Setter
@SuperBuilder()
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class RefreshToken extends BasicAuditing {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "refresh_token_sequence")
    private Long id;
    @Column(nullable = false, unique = true)
    private String token;
    @Column(nullable = false)
    private Instant expiration;
    @Column(nullable = false)
    private boolean revoked;
    @ManyToOne(fetch =  FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;
}
