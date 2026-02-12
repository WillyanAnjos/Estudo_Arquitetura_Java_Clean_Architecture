package com.willyan.cleanarch.application.usecases;

import com.willyan.cleanarch.application.gateways.RepositorioDeUsuario;
import com.willyan.cleanarch.domain.entities.usuario.Usuario;

public class CriarUsuario {
	
	private final RepositorioDeUsuario repositorioDeUsuario;
	
	public CriarUsuario(RepositorioDeUsuario repositorioDeUsuario) {
		this.repositorioDeUsuario = repositorioDeUsuario;
	}
	
	public Usuario cadastrarUsuario(Usuario usuario) {
		return repositorioDeUsuario.cadastrarUsuario(usuario);
	}
}
