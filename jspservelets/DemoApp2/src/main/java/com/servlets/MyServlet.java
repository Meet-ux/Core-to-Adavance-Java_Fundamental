package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyServlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
		
		PrintWriter out = res.getWriter();
		out.println("Hy<br>");
		
		ServletContext ctx = req.getServletContext();
		String str = ctx.getInitParameter("name");
		out.println(str);
	};
	
}
