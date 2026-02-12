package com.willyan.cleanarch.application.gateways;

import java.util.List;

import com.willyan.cleanarch.domain.entities.usuario.Usuario;

public interface RepositorioDeUsuario {
	
	Usuario cadastrarUsuario(Usuario usuario);
	List<Usuario> listarTodos();
}
