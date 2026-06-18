package com.projetologinluan.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "Login")
public class Login {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Digite seu nome: ")
	private String name;
	
	@NotBlank(message = "Digite sua senha: ")
	private String password;
	
	@NotBlank(message = "Digite seu nome de usuário: ")
	private String username;

	public Login(Long id, @NotBlank(message = "Digite seu nome: ") String name,
			@NotBlank(message = "Digite sua senha: ") String password,
			@NotBlank(message = "Digite seu nome de usuário: ") String username) {
		this.id = id;
		this.name = name;
		this.password = password;
		this.username = username;
	}

	public Login() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	

}
