package com.aquaBalance.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuario")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id")
	private Long id;
	
	@Column(name = "Nome")
	private String nome;
	
	@Column(name = "CPF ou CNPJ")
	private Long cpfOuCnpj;
	
	
	public Usuario() {
		super();
	}

	public Usuario(Long id, String nome, Long cpfOuCnpj) {
		super();
		this.id = id;
		this.nome = nome;
		this.cpfOuCnpj = cpfOuCnpj;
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

	public Long getCpfOuCnpj() {
		return cpfOuCnpj;
	}

	public void setCpfOuCnpj(Long cpfOuCnpj) {
		this.cpfOuCnpj = cpfOuCnpj;
	}
	
}