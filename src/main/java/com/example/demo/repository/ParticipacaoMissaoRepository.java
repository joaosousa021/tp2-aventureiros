
package com.example.demo.repository;

import com.example.demo.domain.ParticipacaoId;
import com.example.demo.domain.ParticipacaoMissao;
import com.example.demo.repository.projections.MetricaMissao;
import com.example.demo.repository.projections.RankingAventureiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipacaoMissaoRepository extends JpaRepository<ParticipacaoMissao, ParticipacaoId> {


    @Query("""
       SELECT 
           a.nome AS nome, 
           COUNT(p) AS totalMissoes, 
           COALESCE(SUM(p.recompensaOuro), 0) AS totalOuro, 
           SUM(CASE WHEN p.destaqueMvp = true THEN 1 ELSE 0 END) AS totalMvp 
       FROM ParticipacaoMissao p 
       JOIN p.aventureiro a 
       GROUP BY a.id, a.nome 
       ORDER BY totalOuro DESC
    """)
    List<RankingAventureiro> gerarRankingAventureiros();


    @Query("""
       SELECT 
           m.titulo AS titulo, 
           CAST(m.status AS string) AS status, 
           CAST(m.nivelPerigo AS string) AS nivel, 
           COUNT(p) AS qtdParticipantes, 
           COALESCE(SUM(p.recompensaOuro), 0) AS totalOuroDistribuido 
       FROM Missao m 
       LEFT JOIN ParticipacaoMissao p ON p.missao.id = m.id 
       GROUP BY m.id, m.titulo, m.status, m.nivelPerigo 
       ORDER BY totalOuroDistribuido DESC
    """)
    List<MetricaMissao> gerarRelatorioMetricasMissao();

    List<ParticipacaoMissao> findByMissaoId(Long missaoId);
    List<ParticipacaoMissao> findByAventureiroId(Long aventureiroId);
}