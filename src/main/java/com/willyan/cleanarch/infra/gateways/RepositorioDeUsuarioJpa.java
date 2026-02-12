package com.willyan.cleanarch.infra.gateways;

import java.util.List;

import com.willyan.cleanarch.application.gateways.RepositorioDeUsuario;
import com.willyan.cleanarch.domain.entities.usuario.Usuario;
import com.willyan.cleanarch.infra.persistence.UsuarioEntity;
import com.willyan.cleanarch.infra.persistence.UsuarioRepository;

public class RepositorioDeUsuarioJpa implements RepositorioDeUsuario {
	
	private final UsuarioRepository repositorio;
	private final UsuarioEntityMapper mapper;
	
	public RepositorioDeUsuarioJpa(UsuarioRepository usuarioRepository, UsuarioEntityMapper mapper) {
		this.repositorio = usuarioRepository;
		this.mapper = mapper;
	}
	
	
	@Override
	public Usuario cadastrarUsuario(Usuario usuario) {
		UsuarioEntity entity = mapper.toEntity(usuario);
		var usuarioSalvo = repositorio.save(entity);
		return mapper.toDomain(usuarioSalvo);
	}

	@Override
	public List<Usuario> listarTodos() {
		return repositorio.findAll().stream()
				.map(mapper::toDomain)
				.toList();
	}
}