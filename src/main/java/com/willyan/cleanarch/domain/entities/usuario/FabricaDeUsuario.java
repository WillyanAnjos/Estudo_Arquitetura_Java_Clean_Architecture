package com.willyan.cleanarch.domain.entities.usuario;

import java.time.LocalDate;

import com.willyan.cleanarch.domain.Endereco;

public class FabricaDeUsuario {

	private Usuario usuario;
	
	public Usuario comNomeCpfNascimento(String nome, String cpf, LocalDate nascimento) {
		this.usuario = new Usuario(cpf, nome,nascimento , "");
		return this.usuario;
	}
	
	public Usuario incluiEndereco(String cep, Integer numero, String complemento) {
		this.usuario.setEndereco(new Endereco(cep, numero, complemento));
		return this.usuario;
	}
}