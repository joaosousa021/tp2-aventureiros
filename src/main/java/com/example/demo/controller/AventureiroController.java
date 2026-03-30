package com.example.demo.controller;

import com.example.demo.domain.Aventureiro;
import com.example.demo.domain.enums.ClasseAventureiro;
import com.example.demo.service.AventureiroService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aventureiros")
public class AventureiroController {

    private final AventureiroService service;


    public AventureiroController(AventureiroService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Aventureiro> criar(@RequestBody Aventureiro aventureiro) {
        Aventureiro salvo = service.salvar(aventureiro);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }


    @GetMapping
    public ResponseEntity<Page<Aventureiro>> listar(
            @RequestParam(required = false) Boolean status,
            @RequestParam(required = false) ClasseAventureiro classe,
            @RequestParam(required = false) Integer nivelMinimo,
            Pageable pageable) {

        Page<Aventureiro> pagina = service.buscarComFiltros(status, classe, nivelMinimo, pageable);
        return ResponseEntity.ok(pagina);
    }
}