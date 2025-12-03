package com.curso.spring.mvc.bean;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import net.bytebuddy.utility.nullability.AlwaysNull;


public class Usuario implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6822121031945882424L;

	private int userId;
	
	@NotEmpty(message ="No puede estar vacío.")
	@Size(min = 3, max = 40, message ="Ingrese un valor entre 3 y 40 carácteres.")
	private String nombre;
	
	@NotEmpty(message ="No puede estar vacío.")
	@Size(min = 3, max = 40, message ="Ingrese un valor entre 3 y 40 carácteres.")
	private String apellidoP;
	
	@Size(min = 3, max = 40, message ="Ingrese un valor entre 3 y 40 carácteres.")
	private String apellidoM;
	
	@NumberFormat
	@NotEmpty(message ="No puede estar vacío.")
	@Size(min = 10, max = 10, message ="Ingrese 10 digitos.")
	private String telefono;
	
	@NotEmpty(message ="No puede estar vacío.")
	@Email(message ="No es una cuenta valida.")
	private String email;
	
	@NotEmpty(message ="No puede estar vacío.")
	private String fechaNacimiento;
	
	@AlwaysNull
	private Date fechaAlta;
	
	@NotEmpty(message ="No puede estar vacío.")
	private String validate;
	
	
	public Usuario() {
		userId = 0;
		nombre = new String();
		apellidoP = new String();
		apellidoM = new String();
		telefono = new String();
		email = new String();
		fechaNacimiento = new String();
		fechaAlta = new Date();
		validate = new String();
	}
	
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
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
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


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + userId;
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Usuario))
			return false;
		Usuario other = (Usuario) obj;
		if (userId != other.userId)
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		return true;
	}
	
}
