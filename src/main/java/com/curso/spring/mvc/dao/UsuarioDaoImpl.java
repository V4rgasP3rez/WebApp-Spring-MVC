package com.curso.spring.mvc.dao;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.connection.Conexion;


@Repository
public class UsuarioDaoImpl implements UsuarioDao{

	final static Logger log = Logger.getLogger(UsuarioDaoImpl.class);
	//Conexion a la base de datos
//	@Autowired
//	private SessionFactory sessionFactory;
//	
//	protected Session getSession() {
//		return this.sessionFactory.getCurrentSession();
//	}
	
	
	public boolean guardar(Usuario user) {
//		return getSession().save(user);
		Connection con = null;
		PreparedStatement ps= null;
		boolean res = false;
		try {
			Timestamp fechAlta = new Timestamp(System.currentTimeMillis());
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String dateString = user.getFechaNacimiento();
			Date date = null;
			 try {
		            date = formatter.parse(dateString);
		            System.out.println("Parsed Date: " + date);
		        } catch (ParseException e) {
		            System.err.println("Error parsing date: " + e.getMessage());
		        }
			Timestamp fechNaci = new Timestamp(System.currentTimeMillis());
			if(date != null)
				fechNaci = new Timestamp(date.getTime());
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			String validEncod = encoder.encode(user.getValidate());
			System.out.println(fechNaci);
			System.out.println(validEncod);
			
			String sqlQuery = "insert into dbo.USERS "
					+ "(Nombre, ApellidoP, ApellidoM, Telefono, Email, FechaNacimiento, FechaAlta, Validate)"
					+ "	values(?, ?, ?, ?, ?, ?, ?, ?);";
			
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlQuery);
			ps.setString(1, user.getNombre());
			ps.setString(2, user.getApellidoP());
			ps.setString(3, user.getApellidoM());
			ps.setString(4, user.getTelefono());
			ps.setString(5, user.getEmail());
			ps.setTimestamp(6, fechNaci);
			ps.setTimestamp(7, fechAlta);
			ps.setString(8, validEncod);
			int in = ps.executeUpdate();
			if(in == 1)res = true;
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	public Usuario buscarPorId(int id) {
		Usuario user = null;
//		try {
//			Query query = getSession().getNamedQuery("usuario.buscarPorId");
//			query.setParameter("pUserId", id);
//			user = (Usuario) query.getSingleResult();
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		return user;
	}

	public boolean actualizar(Usuario user) {
		// TODO Auto-generated method stub
		return false;
	}

	public List<Usuario> listar() {
		List<Usuario> users = null;
		Connection con = null;
		PreparedStatement ps= null;
		ResultSet rs= null;
		Usuario user = null;
		try {
			String sqlQuery = "SELECT UserId, Nombre, ApellidoP, ApellidoM, Telefono, Email, "
					+ "FechaNacimiento, FechaAlta, Validate FROM users;";
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlQuery);
			rs = ps.executeQuery();
			users = new ArrayList<Usuario>();
			while(rs.next()){
				user = new Usuario();
				user.setUserId(rs.getInt(1));
				user.setNombre(rs.getString(2));
				user.setApellidoP(rs.getString(3));
				user.setApellidoM(rs.getString(4));
				user.setTelefono(rs.getString(5));
				user.setEmail(rs.getString(6));
				user.setFechaNacimiento(rs.getDate(7).toString());
				user.setFechaAlta(rs.getDate(8));
				user.setValidate(rs.getString(9));
				users.add(user);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			Conexion.close(rs);
			Conexion.close(ps);
			Conexion.close(con);
		}
		return users;
	}

	public boolean eliminar(Usuario user) {
		// TODO Auto-generated method stub
		return false;
	}

}
