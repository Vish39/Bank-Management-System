package com.daoImpl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dao.AccountDao;
import com.model.Account;
import com.util.Connection;

public class AccountDaoImpl implements AccountDao{

	@Override
	public void saveAccount(Account account) {
	
		Session session = Connection.getSessionFactory().openSession();
		Transaction tx = null;
		
		try {
			
			tx = session.beginTransaction();
			
			session.save(account);
			
			tx.commit();
			
		} catch (Exception e) {
			
			if(tx != null) {
				tx.rollback();
			}
			
			throw new RuntimeException("Unable to save account..!");
			
		}finally {
			session.close();
		}
		
	}

	
	
	//FIND ACCOUNT USING ACCOUNT NUMBER
	
	@Override
	public Account getAccountByNumber(String accountNumber) {

		Session session = Connection.getSessionFactory().openSession();
		
		try {
			return session.createQuery(
					"FROM Account WHERE accountNumber = :number",Account.class)
					.setParameter("number", accountNumber)
					.uniqueResult();
			
		} catch (Exception e) {
		
			throw new RuntimeException("Unable to find account",e);
		
		}finally {
			
			session.close();
		}
		
	}

	
	// FIND ACCOUNT USING ACCOUNT ID
	@Override
	public Account getAccountById(int accountId) {
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			
			return session.get(Account.class, accountId);
			
		} catch (Exception e) {
			throw new RuntimeException("Unable to find account",e);
			
		}finally {
			session.close();
		}
		
		
	}

	
	
	  // Get all accounts belonging to one user
	
	@Override
	public List<Account> getAccountsByUserId(int userId) {
		
		  Session session = Connection.getSessionFactory().openSession();
		  
		  try {
			  
			  return session.createQuery(
					  "FROM Account WHERE user.userId = :userId",
					  Account.class)
					  .setParameter("userId", userId)
					  .list();
			
		} catch (Exception e) {
			
			throw new RuntimeException("Unable to fetch user accounts", e);
		
		}finally {
			session.close();
		
		}
	}

	
	
	
	
	//GET ALL ACCOUNT
	@Override
	public List<Account> getAllAccount() {
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			
			return session.createQuery("FROM Account",Account.class)
					.list();
			
		} catch (Exception e) {
			
			throw new RuntimeException("Unable to fetch all account..!",e);
			
		}finally {
			session.close();
		}
	}

	
	
	
	
	@Override
	public void updateAccount(Account account) {
		Session session = Connection.getSessionFactory().openSession();
        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            session.merge(account);

            tx.commit();

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            throw new RuntimeException("Unable to update account", e);

        } finally {

            session.close();
        }
    }
		
	

}
