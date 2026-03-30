
package com.example.demo.repository;

import com.example.demo.domain.Aventureiro;
import com.example.demo.domain.enums.ClasseAventureiro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long> {

    Page<Aventureiro> findByNomeContainingIgnoreCase(String nome, Pageable pageable);


    @Query("""
        SELECT a FROM Aventureiro a 
        WHERE (:status IS NULL OR a.ativo = :status)
        AND (:classe IS NULL OR a.classe = :classe)
        AND (:nivelMinimo IS NULL OR a.nivel >= :nivelMinimo)
    """)
    Page<Aventureiro> buscarComFiltros(
            @Param("status") Boolean status,
            @Param("classe") ClasseAventureiro classe,
            @Param("nivelMinimo") Integer nivelMinimo,
            Pageable pageable
    );
}