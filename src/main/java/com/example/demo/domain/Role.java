
package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.ZonedDateTime;
import java.util.Set;

@Entity
@Table(
        schema = "audit",
        name = "roles",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_role_org_nome", columnNames = {"organizacao_id", "nome"})
        }
)
@Data
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacao_id", nullable = false)
    private Organizacao organizacao;

    @Column(nullable = false)
    private String nome;

    @Column
    private String descricao;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;


    @ManyToMany
    @JoinTable(
            schema = "audit",
            name = "roles_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<Permissao> permissions;
}