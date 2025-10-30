package com.controlefinanceiro.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Conta {
	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private Double saldo;
	
    @OneToMany(mappedBy = "conta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transacoes> transacoes;
	

	public Conta() {
	    this.transacoes = new ArrayList<>();
	}

	public Conta(Long id, Double saldo) {
		this.id = id;
		this.saldo = saldo;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Double getSaldo() {
		return saldo;
	}


	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	
	public void deposito(double valor) {
	    if (valor <= 0) {
	        throw new IllegalArgumentException("Valor do depósito deve ser positivo");
	    }

	    this.saldo += valor;

	    Transacoes transacoes = new Transacoes();
	    transacoes.setTipo("DEPOSITO");
	    transacoes.setValor(valor);
	    transacoes.setData(LocalDateTime.now());
	    transacoes.setConta(this);

	    this.transacoes.add(transacoes);
	}

	public void saque(double valor) {
	    if (valor <= 0) {
	        throw new IllegalArgumentException("Valor do saque deve ser positivo");
	    }
	    if (valor > this.saldo) {
	        throw new IllegalArgumentException("Saldo insuficiente para saque");
	    }

	    this.saldo -= valor;

	    Transacoes transacoes = new Transacoes();
	    transacoes.setTipo("SAQUE");
	    transacoes.setValor(valor);
	    transacoes.setData(LocalDateTime.now());
	    transacoes.setConta(this);

	    this.transacoes.add(transacoes);
	}
	
}
