package com.example.demo.service;

import com.example.demo.domain.Missao;
import com.example.demo.domain.enums.NivelPerigo;
import com.example.demo.domain.enums.StatusMissao;
import com.example.demo.repository.MissaoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

@Service
public class MissaoService {

    private final MissaoRepository repository;

    public MissaoService(MissaoRepository repository) {
        this.repository = repository;
    }

    public Missao salvar(Missao missao) {
        return repository.save(missao);
    }

    public Page<Missao> buscarComFiltros(StatusMissao status, NivelPerigo nivel, ZonedDateTime dataInicio, ZonedDateTime dataFim, Pageable pageable) {
        return repository.buscarComFiltros(status, nivel, dataInicio, dataFim, pageable);
    }
}