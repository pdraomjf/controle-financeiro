package com.augustodev.api_controle_financeiro.controller;

import com.augustodev.api_controle_financeiro.dto.movimentacao.*;
import com.augustodev.api_controle_financeiro.service.MovimentacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/movimentacao")
@RequiredArgsConstructor
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    @PostMapping("/")
    public ResponseEntity<MovimentacaoSalvaAtualizadaDTO> criarMovimentacao(@Valid @RequestBody MovimentacaoPostDTO request) {
        MovimentacaoSalvaAtualizadaDTO movimentacao = movimentacaoService.criar(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(movimentacao);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<MovimentacaoGetDTO>> buscarMovimentacoes(@PathVariable UUID id) {
        List<MovimentacaoGetDTO> movimentacoes = movimentacaoService.buscarTodasPorConta(id);

        return ResponseEntity.status(HttpStatus.OK).body(movimentacoes);
    }

    @PutMapping("/")
    public ResponseEntity<MovimentacaoSalvaAtualizadaDTO> alterarMovimentacao(@RequestBody MovimentacaoPutDTO request) {
        MovimentacaoSalvaAtualizadaDTO movimentacao = movimentacaoService.alterar(request);

        return ResponseEntity.status(HttpStatus.OK).body(movimentacao);
    }

    @GetMapping("/completo")
    public ResponseEntity<List<MovimentacaoGetDTO>> buscarTodasMovimentacoes() {
        List<MovimentacaoGetDTO> movimentacoes = movimentacaoService.buscarTodasPorUsuario();

        return ResponseEntity.status(HttpStatus.OK).body(movimentacoes);
    }

}
