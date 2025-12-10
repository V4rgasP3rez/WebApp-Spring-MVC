package com.curso.spring.mvc.inyeccion;

import org.springframework.stereotype.Component;

@Component("tipoCuenta")
public class TipoCuenta {

	private int id = 0;
	private String descripcion = "<Sin tipo>";
	
	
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
		return "TipoCuenta [id=" + id + ", descripcion=" + descripcion + "]";
	}
	
	
}
