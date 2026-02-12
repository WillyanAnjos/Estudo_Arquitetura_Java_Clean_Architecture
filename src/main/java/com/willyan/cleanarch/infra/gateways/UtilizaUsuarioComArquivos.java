package com.willyan.cleanarch.infra.gateways;

import java.time.LocalDate;

import com.willyan.cleanarch.domain.entities.usuario.Usuario;

public class UtilizaUsuarioComArquivos {
	
	public static void main(String[] args) {
		RepositorioDeUsuarioEmArquivo repositorio = new RepositorioDeUsuarioEmArquivo();
		
		repositorio.cadastrarUsuario(new Usuario("123.456.789-00", "Willyan", LocalDate.parse("1995-10-20"), "will@gmail.com"));
		repositorio.cadastrarUsuario(new Usuario("123.456.789-00", "Joana", LocalDate.parse("1995-10-20"), "will@gmail.com"));
		repositorio.cadastrarUsuario(new Usuario("123.456.789-00", "Cesar", LocalDate.parse("1995-10-20"), "will@gmail.com"));
		repositorio.cadastrarUsuario(new Usuario("123.456.789-00", "Di maria", LocalDate.parse("1995-10-20"), "will@gmail.com"));
	
		
		repositorio.gravarEmArquivo("usuarios.txt");
	}
}
