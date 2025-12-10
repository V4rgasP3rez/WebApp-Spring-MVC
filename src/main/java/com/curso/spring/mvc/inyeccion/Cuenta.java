package com.curso.spring.mvc.inyeccion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("cuenta")
public class Cuenta {

	private int id;
	private Cliente cliente;
	private String codigo;
	private double saldo;
	private Banco banco;
//	Inyección por atributo (Más usado)
	@Autowired
	private TipoCuenta tipoCuenta;
	
//	Inyección por Constructor
	@Autowired
	public Cuenta(Cliente cliente) {
		super();
		this.cliente = cliente;
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public Banco getBanco() {
		return banco;
	}
//	Inyección por metodo setter
	@Autowired
	public void setBanco(Banco banco) {
		this.banco = banco;
	}
	public TipoCuenta getTipoCuenta() {
		return tipoCuenta;
	}
	public void setTipoCuenta(TipoCuenta tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}


	@Override
	public String toString() {
		return "Cuenta [id=" + id + ", cliente=" + cliente + ", codigo=" + codigo + ", saldo=" + saldo + ", banco="
				+ banco + ", tipoCuenta=" + tipoCuenta + "]";
	}
	
	
}
