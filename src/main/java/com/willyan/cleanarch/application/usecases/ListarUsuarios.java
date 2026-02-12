package com.willyan.cleanarch.application.usecases;

import java.util.List;

import com.willyan.cleanarch.application.gateways.RepositorioDeUsuario;
import com.willyan.cleanarch.domain.entities.usuario.Usuario;

public class ListarUsuarios {
	
	private final RepositorioDeUsuario repositorio;
	
	public ListarUsuarios(RepositorioDeUsuario repositorio) {
		this.repositorio = repositorio;
	}
	
	public List<Usuario> obterTodosUsuarios() {
		return repositorio.listarTodos();
	}
}
