package com.willyan.cleanarch.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.willyan.cleanarch.application.gateways.RepositorioDeUsuario;
import com.willyan.cleanarch.application.usecases.CriarUsuario;
import com.willyan.cleanarch.application.usecases.ListarUsuarios;
import com.willyan.cleanarch.infra.gateways.RepositorioDeUsuarioJpa;
import com.willyan.cleanarch.infra.gateways.UsuarioEntityMapper;
import com.willyan.cleanarch.infra.persistence.UsuarioRepository;

@Configuration
public class UsuarioConfig {
	
	@Bean
	CriarUsuario criarUsuario(RepositorioDeUsuario repositorio) {
		return new CriarUsuario(repositorio);
	}
	
	@Bean
	ListarUsuarios listarUsuarios(RepositorioDeUsuario repositorio) {
		return new ListarUsuarios(repositorio);
	}
	
	@Bean
	RepositorioDeUsuarioJpa repositorioDeUsuario(UsuarioRepository repositorio, UsuarioEntityMapper mapper) {
		return new RepositorioDeUsuarioJpa(repositorio, mapper);
	}
	
	@Bean
	UsuarioEntityMapper retornaMapper() {
		return new UsuarioEntityMapper();
	}
}
