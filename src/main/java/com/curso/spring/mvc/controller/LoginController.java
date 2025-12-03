package com.curso.spring.mvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.service.LoginService;


@Controller
public class LoginController {
	
	@Autowired
	private LoginService loginService;
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String showLoginPage() {
		System.out.println("LoginController - showLoginPage");
		return "login";
	}
	
	@RequestMapping(value = "/home", method = RequestMethod.GET)
	public String showHomePage() {
		System.out.println("LoginController - Home");
		return "welcome";
	}
	
	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public String handleUserLogin(ModelMap model, @RequestParam String email, @RequestParam String valid) {
		System.out.println("LoginController - handleUserLogin");
		Usuario user = loginService.login(email, valid);
		
		if (user != null) {
			String usuario = user.getNombre() + " " + user.getApellidoP() + " " + user.getApellidoM();
			model.put("name", usuario);
			System.out.println("Welcome "+ usuario);
			return "welcome";
		}else {
			model.put("errorMessage", "Invalid Credentials");
			System.out.println("Error No Welcome");
			return "login";
		}
	}
	
	
}
