package com.projetologinluan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinluan.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long>{
	
}
