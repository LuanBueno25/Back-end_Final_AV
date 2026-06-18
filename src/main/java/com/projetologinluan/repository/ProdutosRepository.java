package com.projetologinluan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinluan.entities.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
