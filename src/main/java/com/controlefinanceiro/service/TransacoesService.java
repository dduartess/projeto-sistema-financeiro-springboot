package com.controlefinanceiro.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.controlefinanceiro.model.Conta;
import com.controlefinanceiro.model.Transacoes;
import com.controlefinanceiro.repository.ContaRepository;
import com.controlefinanceiro.repository.TransacoesRepository;

@Service
public class TransacoesService {

	private final TransacoesRepository transacoesRepository;
	private final ContaRepository contaRepository;

	public TransacoesService(TransacoesRepository transacoesRepository, ContaRepository contaRepository) {
		this.transacoesRepository = transacoesRepository;
		this.contaRepository = contaRepository;
	}

	public List<Transacoes> listarTodas() {
		return transacoesRepository.findAll();
	}

	@Transactional
	public Transacoes registrarTransacao(Long contaId, Transacoes transacao) {
		Conta conta = contaRepository.findById(contaId).orElseThrow(() -> new RuntimeException("Conta não encontrada"));

		transacao.setConta(conta);

		if (transacao.getTipo().equalsIgnoreCase("DEPOSITO")) {
			conta.deposito(transacao.getValor());
		} else if (transacao.getTipo().equalsIgnoreCase("SAQUE")) {
			conta.saque(transacao.getValor());
		} else {
			throw new RuntimeException("Tipo de transação inválido");
		}

		contaRepository.save(conta);
		return transacoesRepository.save(transacao);
	}
}
