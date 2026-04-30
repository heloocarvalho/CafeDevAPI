package com.helo.br.dtos;

import com.helo.br.entities.Cliente;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ClienteDto {

	private Long id;

	@NotBlank(message = "O nome é obrigatório")
	private String nome;

	@Email(message = "Email inválido")
	@NotBlank(message = "O email é obrigatório")
	private String email;

	public ClienteDto() {
	}

	public ClienteDto(Long id, String nome, String email) {
		this.id = id;
		this.nome = nome;
		this.email = email;
	}

	public ClienteDto(Cliente entity) {
		this.id = entity.getId();
		this.nome = entity.getNome();
		this.email = entity.getEmail();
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}