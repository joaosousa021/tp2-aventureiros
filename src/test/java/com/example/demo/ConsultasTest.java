
package com.example.demo;

import com.example.demo.repository.AventureiroRepository;
import com.example.demo.repository.ParticipacaoMissaoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

@SpringBootTest
class ConsultasTest {

    @Autowired
    private ParticipacaoMissaoRepository participacaoRepo;

    @Autowired
    private AventureiroRepository aventureiroRepo;

    @Test
    void deveExecutarConsultasEGerarLogsSql() {

        System.out.println("\n--- Query 1: Filtros Simples ---");
        aventureiroRepo.buscarComFiltros(true, null, 1, PageRequest.of(0, 10));

        System.out.println("\n--- Query 2: Agregacao (Ranking) ---");
        participacaoRepo.gerarRankingAventureiros();

        System.out.println("\n--- Query 3: Multiplos Relacionamentos (Metricas) ---");
        participacaoRepo.gerarRelatorioMetricasMissao();

        System.out.println("\n--- Consultas finalizadas ---");
    }
}