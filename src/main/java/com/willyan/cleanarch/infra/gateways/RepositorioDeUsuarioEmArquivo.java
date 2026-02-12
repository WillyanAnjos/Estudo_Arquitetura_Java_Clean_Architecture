package com.willyan.cleanarch.infra.gateways;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.willyan.cleanarch.application.gateways.RepositorioDeUsuario;
import com.willyan.cleanarch.domain.entities.usuario.Usuario;

public class RepositorioDeUsuarioEmArquivo implements RepositorioDeUsuario {
	
	List<Usuario> usuarios = new ArrayList<>();
	
	@Override
	public Usuario cadastrarUsuario(Usuario usuario) {
		this.usuarios.add(usuario);
		return usuario;
	}

	@Override
	public List<Usuario> listarTodos() {
		return this.usuarios;
	}
	
	public void gravarEmArquivo(String nomeDoArquivo) {
		FileWriter fw;
		try {
			fw = new FileWriter(nomeDoArquivo);
			fw.write(this.usuarios.toString());
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
}
