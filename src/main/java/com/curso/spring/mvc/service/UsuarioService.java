package com.curso.spring.mvc.service;

import java.util.List;

import com.curso.spring.mvc.bean.Usuario;


public interface UsuarioService {

	public boolean guardar(Usuario user);
	public Usuario buscarPorId(int id);
	public boolean actualizar(Usuario user);
	public List<Usuario> listar();
	public boolean eliminar(Usuario user);
}
