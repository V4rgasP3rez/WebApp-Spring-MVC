package com.curso.spring.mvc.connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Component;

@Component
public abstract class Conexion {
	final static Logger log = Logger.getLogger(Conexion.class.getName());
	
	public static Connection getConexion() {
		Connection connection = null;
		try {
			Properties parms = new Properties();
			parms.setProperty(Context.INITIAL_CONTEXT_FACTORY, "com.ibm.websphere.naming.WsnInitialContextFactory");
		    Context initialcontext = new InitialContext(parms);
		    DataSource datasource = (DataSource) initialcontext.lookup("jndi/devDataSource");
	    	connection = datasource.getConnection();
	    	log.debug("Conexion JDBC Success. " + connection.getSchema().toString());
		    
		} catch (Exception e) {
		    e.printStackTrace();
		}
		return connection;
	}

	public static void close(Connection connection) {
		try {
			if(connection != null) {
				try {
					connection.close();
					log.debug("Cerró Connection");
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void close(PreparedStatement preparedStm) {
		try {
			if(preparedStm != null) {
				try {
					preparedStm.close();
					log.debug("Cerró PreparedStatement");
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void close(ResultSet resultset) {
		try {
			if(resultset != null) {
				try {
					resultset.close();
					log.debug("Cerró ResultSet");
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
