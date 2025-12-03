package com.curso.spring.mvc.service;

import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.dao.UsuarioDao;

@Service
public class UsuarioServiceImpl implements UsuarioService{

	final static Logger log = Logger.getLogger(UsuarioServiceImpl.class.getName());

	@Autowired
	UsuarioDao userDao;
	
	public boolean guardar(Usuario user) {
		boolean guardar =  userDao.guardar(user);
		log.debug("Usuario agregado: " + guardar);
		return guardar;
	}

	public Usuario buscarPorId(int id) {
		log.debug("Buscar usuario con Id: " + id);
		return userDao.buscarPorId(id);
	}


	public boolean actualizar(Usuario user) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<Usuario> listar() {
		return userDao.listar();
	}

	public boolean eliminar(Usuario user) {
		// TODO Auto-generated method stub
		return false;
	}

}
