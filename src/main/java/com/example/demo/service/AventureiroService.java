package com.example.demo.service;

import com.example.demo.domain.Aventureiro;
import com.example.demo.domain.enums.ClasseAventureiro;
import com.example.demo.repository.AventureiroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AventureiroService {

    private final AventureiroRepository repository;

    public AventureiroService(AventureiroRepository repository) {
        this.repository = repository;
    }

    public Aventureiro salvar(Aventureiro aventureiro) {
        return repository.save(aventureiro);
    }


    public Page<Aventureiro> buscarComFiltros(Boolean status, ClasseAventureiro classe, Integer nivelMinimo, Pageable pageable) {
        return repository.buscarComFiltros(status, classe, nivelMinimo, pageable);
    }
}