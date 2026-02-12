package com.willyan.cleanarch.infra.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.willyan.cleanarch.application.usecases.CriarUsuario;
import com.willyan.cleanarch.application.usecases.ListarUsuarios;
import com.willyan.cleanarch.domain.entities.usuario.Usuario;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	private final CriarUsuario criarUsuario;
	private final ListarUsuarios listarUsuarios;

	public UsuarioController(CriarUsuario criarUsuario, ListarUsuarios listarUsuarios) {
		this.criarUsuario = criarUsuario;
		this.listarUsuarios = listarUsuarios;
	}

	@PostMapping
	public UsuarioDto cadastrarUsuario(@RequestBody UsuarioDto dto) {
		var usuarioSalvo = criarUsuario
				.cadastrarUsuario(new Usuario(dto.cpf(), dto.nome(), dto.nascimento(), dto.email()));
		return new UsuarioDto(usuarioSalvo.getCpf(), usuarioSalvo.getNome(), usuarioSalvo.getNascimento(),
				usuarioSalvo.getEmail());
	}
	
	@GetMapping
	public List<UsuarioDto> listarUsuarios() {
		return listarUsuarios.obterTodosUsuarios().stream()
				.map(usuario -> new UsuarioDto(usuario.getCpf(), usuario.getNome(), usuario.getNascimento(), usuario.getEmail()))
				.toList();
	}
}