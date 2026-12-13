package com.Icwd.hiber;

import java.util.*;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.*;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import com.Icwd.hiber.entities.Student;
import com.Icwd.hiber.util.HibernateUtil;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;







public class StudentSave {

	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

	
	//Save
	public void  saveStudent(Student student) {
		try(Session session = sessionFactory.openSession()){
			Transaction beginTransaction = session.beginTransaction();
			session.persist(student);
			beginTransaction.commit();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	//GetByID
	
	public Student getById(long studentID) {
		try(Session session = sessionFactory.openSession()){
			Student student = session.get(Student.class,studentID);
			return student;
		}
		catch(Exception e){
			//TODO : handle exception
			e.printStackTrace();
			return null;
		}
	}
	
	
	//Update
	
	public Student UpdateStudent(long studentID , Student student) {
		try(Session session = sessionFactory.openSession()){
			Transaction transaction = session.beginTransaction();
			
			Student oldStudent  = session.get(Student.class, studentID);
			
			if(oldStudent!=null) {
				oldStudent.setName(student.getName());
				oldStudent.setFatherName(student.getFatherName());
				
				//update more
				Student updatedStudnet= session.merge(oldStudent);
			}
			
			transaction.commit();
			return oldStudent;
			
		}
	}
	
	//Delete Student
	public void deleteStudent(long studentID) {
		try(Session session = sessionFactory.openSession()){
			Transaction transaction = session.beginTransaction();
			
			Student student = session.get(Student.class, studentID);
			if(student!=null) {
				session.remove(student);
			}
			transaction.commit();
		}
	}
	//HQL [JPA] --> native query
	//Database Independent
	
	//Get all student using hql
	public List<Student> getallStudent(){
		try(Session session = sessionFactory.openSession()){
			String getHQL = "FROM Student";
			Query<Student> query = session.createQuery(getHQL,Student.class);
			
			return query.list();
		}
	}
	
	//Get All Students By Name
	public Student getStudentByNameHQL(String name) {
		try(Session session = sessionFactory.openSession()){
			String getByNameHQL = "FROM Student WHERE name =:studentName";
			Query<Student> query = session.createQuery(getByNameHQL,Student.class);
			query.setParameter("studentName", name);
			return query.uniqueResult();
		}
	}
	
	//Criteria API;
	//Get All Student of same College
	
	public List<Student> getStudentByCollegeCriteria(String college){
		try(Session session = sessionFactory.openSession()){
			 HibernateCriteriaBuilder criteriaBuilder =session.getCriteriaBuilder();
			 CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);
			 Root<Student> root = query.from(Student.class);
			 
			 query.select(root).where(criteriaBuilder.equal(root.get("college"), college));
			 
			 Query<Student> query2 = session.createQuery(query);
			 
			 return query2.getResultList();
		}
	}
	
	// HQL pagination — simplest approach
	public List<Student> getStudentsByPage(int pageNumber, int pageSize) {
	    try (Session session = sessionFactory.openSession()) {
	        String hql = "FROM Student";
	        Query<Student> query = session.createQuery(hql, Student.class);

	        // pageNumber is 0-based (0 = first page)
	        query.setFirstResult(pageNumber * pageSize);  // offset
	        query.setMaxResults(pageSize);                // limit

	        return query.list();
	    }
	    catch (Exception e) {
	        e.printStackTrace();
	        return Collections.emptyList();
	    }
	}
	
	
}
