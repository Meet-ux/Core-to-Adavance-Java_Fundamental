package Servlet;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/first") 
public class FirstServlet implements Servlet {

	private ServletConfig servletConfig;
	//Lifecycle Methood 
	
	@Override
	public void init(ServletConfig arg0) throws ServletException {
		this.servletConfig=arg0;
		// TODO Auto-generated method stub
		System.out.println("Initializing Servlet"); 
	}
	
	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Service Request"); 
	}
	
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("Destroying Servlet"); 
		
	}

	
	
	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		
		return this.servletConfig;
	}
	
	//Non Lifecycle Methood
	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return "This Servlet is created by the Author:Meet";
	}
	
	 

}
