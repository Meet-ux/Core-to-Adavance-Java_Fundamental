package com.Icwd.hiber;

import java.lang.*;
import java.security.cert.Certificate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Icwd.hiber.entities.Student;
import com.Icwd.hiber.util.HibernateUtil;
//import com.Icwd.hiber.entities.Certificate;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	StudentService student
//        System.out.println( "Hello Runnig App.java creating student object" );
//        
//        
//        //System.out.println(sessionFactory);
//        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
//        Session session = sessionFactory.openSession();
//        Transaction transaction = null;
//        
//        Student student = new Student();
//        student.setName("Don Singh");
//        student.setFatherName("John Singh");
//        student.setCollege("Sinhghad");
//        student.setPhone("123445678");
//        student.setActive(true);
//        student.setAbout("Hello He is an looser");
//        
//        com.Icwd.hiber.entities.Certificate certificate = new com.Icwd.hiber.entities.Certificate();
//        certificate.setTitle("Java Dev Cert");
//        certificate.setAbout("Java Developement Cert on udemy");
//        certificate.setStudent(student);
//        
//        com.Icwd.hiber.entities.Certificate certificate1 = new com.Icwd.hiber.entities.Certificate();
//        certificate1.setTitle("Python Dev Cert");
//        certificate1.setAbout("Python Developement Cert on udemy");
//        certificate1.setStudent(student);
//        
//        student.getCertificates().add(certificate);
//        student.getCertificates().add(certificate1);
//        
//        
////        Certificate certificate = new Certificate();
//        
//        
//        try {
//        	transaction = session.beginTransaction();      
//        	session.persist(student);
//        	transaction.commit();
//        	System.out.println("Student saved succesfully");
//        }
//        catch(Exception e){
//        	if(transaction !=null ){
//        		transaction.rollback();
//        	}
//        		e.printStackTrace();
//        }
//        finally {
//        	System.out.println("Finally Block executed");
//        	session.close();
//        }
        
    }  
}
