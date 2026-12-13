package com.Icwd.hiber.util;

import org.hibernate.cfg.Configuration;

import java.security.cert.Certificate;

import org.hibernate.SessionFactory;
//import com.mysql.cj.xdevapi.SessionFactory;

public class HibernateUtil {
	private static SessionFactory sessionFactory;
	
	static {
		try {
			if(sessionFactory == null) {
				sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			}
		
		}
		catch(Exception e){
			throw new RuntimeException("Error in Creating Session Factory "+e.getMessage());
		}
	}
	public static SessionFactory getSessionFactory(){
		return sessionFactory;
	}
	
}

