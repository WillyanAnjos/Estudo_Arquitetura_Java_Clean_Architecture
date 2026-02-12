package com.willyan.cleanarch.infra.gateways;

import com.willyan.cleanarch.domain.entities.usuario.Usuario;
import com.willyan.cleanarch.infra.persistence.UsuarioEntity;

public class UsuarioEntityMapper {
	
	public UsuarioEntity toEntity(Usuario usuario) {
		return new UsuarioEntity(usuario.getCpf(), usuario.getNome(),usuario.getNascimento(), usuario.getEmail());
	}
	
	public Usuario toDomain(UsuarioEntity entity) {
		return new Usuario(entity.getCpf(), entity.getNome(), entity.getNascimento(), entity.getEmail());
	}
}
