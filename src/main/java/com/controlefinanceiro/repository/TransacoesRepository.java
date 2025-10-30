package com.controlefinanceiro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controlefinanceiro.model.Transacoes;

public interface TransacoesRepository extends JpaRepository<Transacoes, Long>{

}
