package com.controlefinanceiro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.controlefinanceiro.model.Transacoes;
import com.controlefinanceiro.service.TransacoesService;

@RestController
@RequestMapping("/transacoes")
public class TransacoesController {

    private final TransacoesService transacoesService;

    public TransacoesController(TransacoesService transacoesService) {
        this.transacoesService = transacoesService;
    }

    @GetMapping
    public List<Transacoes> listarTransacoes() {
        return transacoesService.listarTodas();
    }

    @PostMapping("/{contaId}")
    public ResponseEntity<Transacoes> registrarTransacao(
            @PathVariable Long contaId,
            @RequestBody Transacoes transacao) {
        try {
            Transacoes novaTransacao = transacoesService.registrarTransacao(contaId, transacao);
            return ResponseEntity.ok(novaTransacao);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
