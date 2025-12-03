package com.curso.spring.mvc.config;

import javax.servlet.Filter;

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import com.curso.spring.mvc.dao.LoginDaoImpl;
import com.curso.spring.mvc.dao.UsuarioDaoImpl;
import com.curso.spring.mvc.service.LoginServiceImpl;
import com.curso.spring.mvc.service.UsuarioServiceImpl;
import com.opensymphony.sitemesh.webapp.SiteMeshFilter;


public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{

	@Override
	protected Class<?>[] getRootConfigClasses() {
		Class<?>[] classes = new Class<?>[]{
			LoginServiceImpl.class,
			UsuarioServiceImpl.class,
			LoginDaoImpl.class,
			UsuarioDaoImpl.class,
			ViewResolver.class
		};
		return classes;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class<?>[]{WebConfig.class};
	}
	
	@Override
	protected Filter[] getServletFilters() {
		CharacterEncodingFilter characterEncodingFilter = new CharacterEncodingFilter();
		characterEncodingFilter.setEncoding("UTF-8");
		return new Filter[]{ characterEncodingFilter, new SiteMeshFilter() };
	}

	@Override
	protected String[] getServletMappings() {
		return new String[]{"/"};
	}
	
	

}
