package com.daoImpl;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dao.UserDao;
import com.model.User;
import com.util.Connection;

public class UserDaoImpl implements UserDao {

	@Override
	public void saveUser(User user) {
		
		Session session = Connection.getSessionFactory().openSession();
		
		Transaction tx = null;
		
		try {
			tx = session.beginTransaction();
			
			session.save(user);
			
			tx.commit();
			
		}catch(Exception e){
			
			if(tx != null) {
				tx.rollback();
			}
			
			e.printStackTrace();
			
			throw new RuntimeException("Unable to save user", e);
			
		}finally {
			
			session.close();
		}
		
	}

	@Override
	public User getUserByEmail(String email) {
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			User user = session.createQuery("FROM User WHERE email = :email",User.class)
					    .setParameter("email", email)
					    .uniqueResult();
			
			return user;
			
		}catch(Exception e) {
			
			e.printStackTrace();
			throw new RuntimeException("Unable to find user", e);
			
		}finally {
			session.close();
		}
		
	}
	
	

	@Override
	public User getUserById(int userId) {
		
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			User user = session.get(User.class, userId);
			
			return user;
			
		}catch(Exception e ) {
			
			e.printStackTrace();
			throw new RuntimeException("Unable to find user", e);
			
		}finally {
			session.clear();
			
		}
		
	}

	@Override
	public List<User> getAllUsers() {
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			
			List<User> users = session.createQuery("FROM User", User.class).getResultList();
			
			return users;
			
		} catch (Exception e) {
			
			e.printStackTrace();
			throw new RuntimeException("Unable to fetch users", e);
			
		}finally {
			session.close();
		}
	
		
	}
	
	

}
