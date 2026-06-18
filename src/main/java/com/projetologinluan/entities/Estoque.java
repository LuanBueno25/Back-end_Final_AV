package com.projetologinluan.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "estoque")
public class Estoque {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Digite a localização: ")
	private String localizacao;
	
	@NotNull(message = "Digite a quantidade: ")
	private Long quantidade;
	


	public Estoque() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Estoque(Long id, @NotBlank(message = "Digite a localização: ") String localizacao,
			@NotBlank(message = "Digite a quantidade: ") Long quantidade, Produtos produto) {
		super();
		this.id = id;
		this.localizacao = localizacao;
		this.quantidade = quantidade;
		this.produto = produto;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id_estoque) {
		this.id = id_estoque;
	}


	public String getLocalizacao() {
		return localizacao;
	}


	public void setLocalizacao(String localizacao) {
		this.localizacao = localizacao;
	}


	public Long getQuantidade() {
		return quantidade;
	}


	public void setQuantidade(Long quantidade) {
		this.quantidade = quantidade;
	}


	public Produtos getProduto() {
		return produto;
	}


	public void setProduto(Produtos produto) {
		this.produto = produto;
	}
	
	@OneToOne
    @JoinColumn(name = "id_produto", nullable = false) // Mapeia a coluna da chave estrangeira
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Produtos produto;
	
}