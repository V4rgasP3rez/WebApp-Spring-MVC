package com.curso.spring.mvc.inyeccion;

import org.springframework.stereotype.Component;

@Component("cliente")
public class Cliente {

	private int id = 0;
	private String nombre = "<Sin info>";
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	@Override
	public String toString() {
		return "Cliente [id=" + id + ", nombre=" + nombre + "]";
	}
	
	
}
