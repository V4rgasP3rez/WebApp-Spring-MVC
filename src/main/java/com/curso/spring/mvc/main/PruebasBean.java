package com.curso.spring.mvc.main;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.curso.spring.mvc.bean.Curso;
import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.connection.Conexion;
import com.curso.spring.mvc.dao.LoginDaoImpl;
import com.curso.spring.mvc.inyeccion.Cuenta;

public class PruebasBean implements Serializable{

	public static ApplicationContext context;
	/**
	 * 
	 */
	private static final long serialVersionUID = -1731559433500397906L;

	public static void main(String[] args) {
//		context = new ClassPathXmlApplicationContext("applicationContext.xml");
		/**
		Curso curso = (Curso) context.getBean("curso");
		curso.setCodigo("001");
		System.out.println(curso.toString());
		
		Curso curso2 = (Curso) context.getBean("curso");
		System.out.println(curso2.toString()); **/
		
//		Cuenta cuenta = (Cuenta) context.getBean("cuenta");
//		System.out.println(cuenta.toString());

		
	
	}
}
