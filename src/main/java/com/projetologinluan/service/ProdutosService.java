package com.projetologinluan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinluan.entities.Produtos;
import com.projetologinluan.repository.ProdutosRepository;

@Service
public class ProdutosService {

	final private ProdutosRepository produtosRepository;

	public ProdutosService(ProdutosRepository produtosRepository) {
		this.produtosRepository = produtosRepository;
	}

	public List<Produtos> buscarTodosProdutos() {
		return produtosRepository.findAll();
	}

	public Produtos buscarProdutosPorId(Long id) {
		Optional<Produtos> produtos = produtosRepository.findById(id);
		return produtos.orElse(null);
	}

	public Produtos salvarProdutos(Produtos atProdutos) {
		return produtosRepository.save(atProdutos);
	}

	public Produtos atualizarProdutos(Long id, Produtos alterarU) {
		Optional<Produtos> existeProdutos = produtosRepository.findById(id);
		if (existeProdutos.isPresent()) {
			Produtos produtos = existeProdutos.get();
			BeanUtils.copyProperties(alterarU, produtos, "id");
			return produtosRepository.save(produtos);
		}
		return null;
	}

	public Boolean apagarProdutos(Long id) {
		Optional<Produtos> exeProdutos = produtosRepository.findById(id);
		if (exeProdutos.isPresent()) {
			produtosRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
