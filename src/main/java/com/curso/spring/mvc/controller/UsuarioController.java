package com.curso.spring.mvc.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.service.UsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;
	
	@RequestMapping(value = "/ver", method = RequestMethod.GET)
	public String verUsuarios(Model model) {
		System.out.println("Listar todos los usuarios >");
		model.addAttribute("usuarios", usuarioService.listar());
		
		return "usuario/ver";
	}
	
	@RequestMapping(value="/nuevo", method = RequestMethod.GET)
	public String nuevoUsuario(Model model) {
		System.out.println("Nuevo usuario >");
		model.addAttribute("usuario", new Usuario());
		
		return "usuario/nuevo";
	}
	
	@RequestMapping(value = "/guardar", method = RequestMethod.POST)
	public String guardarUsuario(@ModelAttribute("usuario") @Validated Usuario usuario, 
			BindingResult bindingResult, HttpServletRequest request, ModelMap model){
		
		System.out.println("Guardar datos del usuario nuevo >");
		String fech = usuario.getFechaNacimiento();
		System.out.println("Fecha de nacimiento: " + fech);
		
		if(bindingResult.hasErrors()) {
			System.out.println("Existen errores en los campos >");
			return "usuario/nuevo";
		}
		
		this.usuarioService.guardar(usuario);
		return "redirect:/usuario/ver";
		
	}
}
