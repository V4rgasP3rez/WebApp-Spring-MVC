package com.curso.spring.mvc.dao;

import com.curso.spring.mvc.bean.Usuario;

public interface LoginDao {

	public Usuario login(String email, String validate);
	
	public Usuario findBySSO(String sso);
}
