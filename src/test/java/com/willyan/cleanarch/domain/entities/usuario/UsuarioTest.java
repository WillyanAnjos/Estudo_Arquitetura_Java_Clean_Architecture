package com.willyan.cleanarch.domain.entities.usuario;

import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {
	
	@Test
	public void naoDeveCriarUsuarioComCpfInvalido() {
		
		Assertions.assertThrows(IllegalArgumentException.class, 
				() -> new Usuario("00000000000", "João", LocalDate.parse("1999-08-28"),"joao@gmail.com"));
	}
	
	
	@Test
	public void deveCriarUsuarioComFabricaDeUsuario() {
		FabricaDeUsuario fabrica = new FabricaDeUsuario();
		Usuario usuario = fabrica.comNomeCpfNascimento("Maria", "123.456.789-00", LocalDate.parse("1990-05-15"));
		
		Assertions.assertEquals("Maria",usuario.getNome());
		
		usuario = fabrica.incluiEndereco("12345-678", 100, "Apto 101");
		
		Assertions.assertEquals("12345-678", usuario.getEndereco().getCep());
	}
}
