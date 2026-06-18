package com.projetologinluan.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Table
@Entity
public class Produtos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@NotBlank()
	@Column(name = "nome")
	private String nome;
	
	@NotBlank()
	@Column(name = "descricao")
	private String descricao;
	
	
	@NotNull()
	@Column(name = "preco")
	private Double preco;

	@NotBlank(message = "Digite seu nome: ")
	private String url;
	
	
	
	public Produtos() {
		super();
	}



	public Produtos(Long id, @NotBlank String nome, @NotBlank String descricao, @NotNull Double preco,
			@NotBlank(message = "Digite seu nome: ") String url) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.preco = preco;
		this.url = url;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public String getDescricao() {
		return descricao;
	}



	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}



	public Double getPreco() {
		return preco;
	}



	public void setPreco(Double preco) {
		this.preco = preco;
	}



	public String getUrl() {
		return url;
	}



	public void setUrl(String url) {
		this.url = url;
	}
	
	public Estoque getEstoque() {
	    return estoque;
	}

	public void setEstoque(Estoque estoque) {
	    this.estoque = estoque;
	}
	
	
	
	@OneToOne(mappedBy = "produto", cascade = CascadeType.ALL)
    private Estoque estoque;
}
