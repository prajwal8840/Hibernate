package com.tap;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.tap.model.Student;

public class app {
	
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		
		cfg.configure();
		
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory factory = cfg.buildSessionFactory();
		
		Session session = factory.openSession();
		
//		Student std = session.get(Student.class,2);
		
//		System.out.println("before updation "+ std);
//		
//		std.setEmail("raj123@gmail.com");
//		
//		session.update(std);
//		
//		Student std2 = session.get(Student.class,1);
//		
//		System.out.println("after updation "+ std2);
		
//		session.delete(std);
		
		
//		Student std = new Student("Ganesh","ganesh@gmail.com","civil");
//		
//		session.save(std);
		
		
//		String HQL = "FROM Student s";	//Hibernate Query Language
//		
//		Query q = session.createQuery(HQL);
//		
//		List<Student> list = q.getResultList();
//		
//		for (Student student : list) {
//			System.out.println(student);
//		}
		
		String HQL = "DELETE FROM Student s WHERE s.department = 'AIML'";
		
		Query q = session.createQuery(HQL);
		
		Transaction tx = session.beginTransaction();
		
		int res = q.executeUpdate();
		
		System.out.println(res);
		
		
		tx.commit();
		
		
	}
}
