package com.py.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.py.entity.User;

public class App {
	public static void main(String[] args) {
		
		//===========Insert Operation=======
		
//		User user1 = new User();
//		user1.setName("Amit");
//		user1.setEmail("amit@gmail.com");
//		user1.setPassword("Amit123");
//		user1.setGender("Male");
//		user1.setCity("UP");
		
//		User user2 = new User();
//		user2.setEmail("deepak@gmail.com");
//		user2.setPassword("Deepak123");
//		user2.setGender("Male");
//		user2.setCity("Mumbai");
//		user2.setName("Deepak");
		
//		User user3 = new User();
//		user3.setName("Priya");
//		user3.setEmail("priya@gmail.com");
//		user3.setPassword("Priya123");
//		user3.setGender("Female");
//		user3.setCity("Bihar");

		Configuration cfg = new Configuration();
		cfg.configure("/com/py/config/hibernet.cfg.xml");

		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
//      =============Insert Operation
//		try {
//			session.save(user3);
//			transaction.commit();
//			System.out.println("Data Added Successfully");
//
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Data not Added ");
//		}
		
		
		//=======Select Operation=======
		
//		try {
//			
//			User user = session.get(User.class, 3);
//			if(user != null) {
//			System.out.println(user.getId());
//			System.out.println(user.getName());
//			System.out.println(user.getEmail());
//			System.out.println(user.getPassword());
//			System.out.println(user.getGender());
//			System.out.println(user.getCity());
//			}
//			
//		} catch (Exception e) {
//			System.out.println("User not found");
//			e.printStackTrace();
//		}
		
		
//      =============Update Operation
//	
//		try {
//			User user = session.get(User.class, 2);
//			session.saveOrUpdate(user);
//			user.setCity("Kerala");
//			transaction.commit();
//			System.out.println("Data Updated Successfully");
//
//		} catch (Exception e) {
//			transaction.rollback();
//			e.printStackTrace();
//			System.out.println("Data not Updated ");
//		}
		
//      =============Delete Operation
		
		try {
			User user = new User();
			user.setId(3);
			
			session.delete(user);
			transaction.commit();
			
			System.out.println("Data Deleted Successfully");

		} catch (Exception e) {
			transaction.rollback();
			e.printStackTrace();
			System.out.println("Data not deleted ");
		}
		
	}
}
