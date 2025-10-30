package com.controlefinanceiro.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.controlefinanceiro.model.Conta;
import com.controlefinanceiro.repository.ContaRepository;

@Service
public class ContaService {

	@Autowired
	private ContaRepository contaRepository;
	
	public List<Conta> listarTodos(){
		return contaRepository.findAll();
	}
	
	public Conta salvar(Conta conta) {
		return contaRepository.save(conta);
	}
	
	public void deletar(Long id) {
		contaRepository.deleteById(id);
	}
	
	public Conta atualizar(Long id, Conta conta) {
		if(contaRepository.existsById(id)) {
			conta.setId(id);
			return contaRepository.save(conta);
		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta não encontrada");
		}
	}
	
	public Optional<Conta> findById(Long id){
		return contaRepository.findById(id);
	}
	
	public Conta depositar(Long idConta, double valor) {
	    Conta conta = contaRepository.findById(idConta)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta não encontrada"));
	    conta.setSaldo(conta.getSaldo() + valor);
	    return contaRepository.save(conta);
	}

	public Conta sacar(Long idConta, double valor) {
	    Conta conta = contaRepository.findById(idConta)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta não encontrada"));
	    if (conta.getSaldo() < valor) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Saldo insuficiente");
	    }
	    conta.setSaldo(conta.getSaldo() - valor);
	    return contaRepository.save(conta);
	}

	
	}

