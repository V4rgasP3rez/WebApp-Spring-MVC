package com.curso.spring.mvc.model;

import java.io.Serializable;
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "USERS")

//Hibernate Query Language HQL
@NamedQueries({
	@NamedQuery(name = "usuario.buscarTodo", query = "from USERS u"),
	@NamedQuery(name = "usuario.buscarPorId", query = "from USERS u where u.UserId = :pUserId")})

public class Usuario implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2362597681784950069L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "userId", unique = true, nullable = false)
	private int userId;
	
	@Column(name = "nombre", length = 40, nullable = false)
	private String nombre;
	
	@Column(name = "apellidoP", length = 40, nullable = false)
	private String apellidoP;
	
	@Column(name = "apellidoM", length = 40)
	private String apellidoM;
	
	@Column(name = "telefono", length = 40)
	private String telefono;
	
	@Column(name = "email", length = 40, nullable = false)
	private String email;
	
	@Column(name = "fechaNacimiento", length = 40)
	private Date fechaNacimiento;
	
	@Column(name = "fechaAlta", length = 40)
	private Date fechaAlta;
	
	@Column(name = "validate", length = 50, nullable = false)
	private String validate;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidoP() {
		return apellidoP;
	}

	public void setApellidoP(String apellidoP) {
		this.apellidoP = apellidoP;
	}

	public String getApellidoM() {
		return apellidoM;
	}

	public void setApellidoM(String apellidoM) {
		this.apellidoM = apellidoM;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public String getValidate() {
		return validate;
	}

	public void setValidate(String validate) {
		this.validate = validate;
	}
	
	
}
