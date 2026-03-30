
package com.example.demo.domain;

import com.example.demo.domain.enums.PapelMissao;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.ZonedDateTime;

@Entity
@Table(schema = "aventura", name = "participacoes_missao")
@Data
@NoArgsConstructor
public class ParticipacaoMissao {


    @EmbeddedId
    private ParticipacaoId id = new ParticipacaoId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("missaoId")
    @JoinColumn(name = "missao_id", nullable = false)
    private Missao missao;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("aventureiroId")
    @JoinColumn(name = "aventureiro_id", nullable = false)
    private Aventureiro aventureiro;

    @Enumerated(EnumType.STRING)
    @Column(name = "papel_missao", nullable = false)
    private PapelMissao papel;

    @Column(name = "recompensa_ouro")
    private Integer recompensaOuro = 0;

    @Column(name = "destaque_mvp", nullable = false)
    private Boolean destaqueMvp = false;

    @Column(name = "data_registro", nullable = false, updatable = false)
    private ZonedDateTime dataRegistro = ZonedDateTime.now();
}