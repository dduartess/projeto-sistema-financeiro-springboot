package com.controlefinanceiro.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class Transacoes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double valor;
    private String descricao;
    private String tipo;
    private LocalDateTime data;

    @ManyToOne
    @JoinColumn(name = "conta_id")
    private Conta conta;

    public Transacoes() {}

    public Transacoes(Long id, double valor, String descricao, String tipo, LocalDateTime data, Conta conta) {
		super();
		this.id = id;
		this.valor = valor;
		this.descricao = descricao;
		this.tipo = tipo;
		this.data = data;
		this.conta = conta;
	}



	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public Long getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Transacoes other = (Transacoes) obj;
        return Objects.equals(id, other.id);
    }


}