package com.example.demo.controller;

import com.example.demo.domain.Missao;
import com.example.demo.domain.enums.NivelPerigo;
import com.example.demo.domain.enums.StatusMissao;
import com.example.demo.service.MissaoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.ZonedDateTime;

@RestController
@RequestMapping("/missoes")
public class MissaoController {

    private final MissaoService service;

    public MissaoController(MissaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Missao> criar(@RequestBody Missao missao) {
        Missao salva = service.salvar(missao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    public ResponseEntity<Page<Missao>> listar(
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false) NivelPerigo nivel,
            @RequestParam(required = false) ZonedDateTime dataInicio,
            @RequestParam(required = false) ZonedDateTime dataFim,
            Pageable pageable) {

        Page<Missao> pagina = service.buscarComFiltros(status, nivel, dataInicio, dataFim, pageable);
        return ResponseEntity.ok(pagina);
    }
}