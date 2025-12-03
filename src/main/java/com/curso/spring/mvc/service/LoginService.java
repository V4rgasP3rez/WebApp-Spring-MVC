package com.curso.spring.mvc.service;

import com.curso.spring.mvc.bean.Usuario;

public interface LoginService {

	public Usuario login(String email, String validate);
	
	public Usuario findBySso(String sso);
}
