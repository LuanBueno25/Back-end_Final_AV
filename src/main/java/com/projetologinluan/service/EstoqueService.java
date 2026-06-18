package com.projetologinluan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinluan.entities.Estoque;
import com.projetologinluan.repository.EstoqueRepository;

@Service
public class EstoqueService {
	final private EstoqueRepository estoqueRepository;
	
	public EstoqueService(EstoqueRepository estoqueRepository) {
		this.estoqueRepository = estoqueRepository;
	}

	public List<Estoque> buscarTodosEstoque() {
		return estoqueRepository.findAll();
	}

	public Estoque buscarEstoquePorId(Long id) {
		Optional<Estoque> estoque = estoqueRepository.findById(id);
		return estoque.orElse(null);
	}

	public Estoque salvarEstoque(Estoque atEstoque) {
		return estoqueRepository.save(atEstoque);
	}

	public Estoque atualizarEstoque(Long id, Estoque alterarU) {
		Optional<Estoque> existeEstoque = estoqueRepository.findById(id);

		if (existeEstoque.isPresent()) {
			Estoque estoque = existeEstoque.get();

			BeanUtils.copyProperties(alterarU, estoque, "id");

			return estoqueRepository.save(estoque);
		}

		return null;
	}

	public Boolean apagarEstoque(Long id) {
		Optional<Estoque> exeEstoque = estoqueRepository.findById(id);

		if (exeEstoque.isPresent()) {
			estoqueRepository.deleteById(id);
			return true;
		}

		return false;
	}
}
