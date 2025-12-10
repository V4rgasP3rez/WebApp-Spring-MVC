package com.curso.spring.mvc.inyeccion;

import org.springframework.stereotype.Component;

@Component("banco")
public class Banco {

	private int id = 0;
	private String descripcion = "<Banco de México>";
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	@Override
	public String toString() {
		return "Banco [id=" + id + ", descripcion=" + descripcion + "]";
	}
	
	
}
