
package com.example.demo.repository;

import com.example.demo.domain.Missao;
import com.example.demo.domain.enums.NivelPerigo;
import com.example.demo.domain.enums.StatusMissao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.ZonedDateTime;

@Repository
public interface MissaoRepository extends JpaRepository<Missao, Long> {

    @Query("""
        SELECT m FROM Missao m 
        WHERE (:status IS NULL OR m.status = :status)
        AND (:nivel IS NULL OR m.nivelPerigo = :nivel)
        AND (cast(:dataInicio as timestamp) IS NULL OR m.createdAt >= :dataInicio)
        AND (cast(:dataFim as timestamp) IS NULL OR m.createdAt <= :dataFim)
    """)
    Page<Missao> buscarComFiltros(
            @Param("status") StatusMissao status,
            @Param("nivel") NivelPerigo nivel,
            @Param("dataInicio") ZonedDateTime dataInicio,
            @Param("dataFim") ZonedDateTime dataFim,
            Pageable pageable
    );
}