package com.curso.spring.mvc.bean;

import java.io.Serializable;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Scope("prototype")
@Service
public class Curso implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -56139836209063787L;

	private int id;
	private String codigo;
	private String descripcion;
	private int cantidad;
	
	
	public Curso() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Curso(int id) {
		super();
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	@Override
	public String toString() {
		return "Curso [id=" + id + ", codigo=" + codigo + ", descripcion=" + descripcion + ", cantidad=" + cantidad
				+ "]";
	}
	
	
}
