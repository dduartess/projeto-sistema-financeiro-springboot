package com.controlefinanceiro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controlefinanceiro.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long>{

}
