package com.curso.spring.mvc.service;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.dao.LoginDao;

@Service
public class LoginServiceImpl implements LoginService{

	final static Logger log = Logger.getLogger(UsuarioServiceImpl.class.getName());
	
	@Autowired
	LoginDao loginDao;
	
	public Usuario login(String email, String validate) {
		log.debug("Usuario login " + email);
		return loginDao.login(email, validate);
	}

	public Usuario findBySso(String sso) {
		log.debug("User Login Service - findBySso: " + sso);
		return loginDao.findBySSO(sso);
	}


}
