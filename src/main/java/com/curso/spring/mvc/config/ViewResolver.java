package com.curso.spring.mvc.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.AbstractUrlBasedView;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Component
public class ViewResolver extends InternalResourceViewResolver{

	public ViewResolver() {
		super();
		setPrefix("/WEB-INF/views/");
		setSuffix(".jsp");
	}
	
	@Override
	protected AbstractUrlBasedView buildView(String viewName) throws Exception {
		if (viewName.isEmpty() || viewName.endsWith("/")) {
			viewName += "index";
		}
		return super.buildView(viewName);
	}
}
