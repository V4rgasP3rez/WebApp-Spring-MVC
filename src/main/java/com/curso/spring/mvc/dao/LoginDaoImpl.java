package com.curso.spring.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.log4j.Logger;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import com.curso.spring.mvc.bean.Usuario;
import com.curso.spring.mvc.connection.Conexion;

@Repository
public class LoginDaoImpl implements LoginDao {

	final static Logger log = Logger.getLogger(LoginDaoImpl.class.getName());
	

	public Usuario login(String email, String validate) {
		Connection con = null;
		PreparedStatement ps= null;
		ResultSet rs= null;
		Usuario user = null;
		try {
			String sqlQuery = "SELECT Validate, UserId, Nombre, ApellidoP, ApellidoM"
					+ " FROM users WHERE Email = ?;";
			
			log.info("Antes de la Conexion");
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlQuery);
			ps.setString(1, email);
			rs = ps.executeQuery();
			
			BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			
			while(rs.next()){
				if(passwordEncoder.matches(validate, rs.getString(1))) {
					user = new Usuario();
					user.setUserId(rs.getInt(2));
					user.setNombre(rs.getString(3));
					user.setApellidoP(rs.getString(4));
					user.setApellidoM(rs.getString(5));
				}
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			Conexion.close(rs);
			Conexion.close(ps);
			Conexion.close(con);
		}
		return user;
	}


	public Usuario findBySSO(String sso) {
	
		return null;
	}


}
