package com.daoImpl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dao.TransactionDao;
import com.model.TransactionHistory;
import com.util.Connection;

public class TransactionDaoImpl implements TransactionDao{

	@Override
	public void saveTransaction(TransactionHistory transaction) {
		
	   Session session = Connection.getSessionFactory().openSession();
	   
	   Transaction tx = null;
	   
	   try {
		   
		   tx = session.beginTransaction();
		   
		   session.save(transaction);
		   
		   tx.commit();
		
	} catch (Exception e) {
		
		if(tx != null) {
			tx.rollback();
		}
		
		throw new RuntimeException("Unable to save Transaction...!", e);
		
	}finally {
		session.close();
	}
		
	}

	@Override
	public List<TransactionHistory> getTransactionsByAccountId(int accountId) {
		
		Session session = Connection.getSessionFactory().openSession();
		
		
		try {
			
			return session.createQuery(
					"FROM TransactionHistory WHERE account.accountId = :accountId ORDER BY transactionDate DESC",
					TransactionHistory.class)
					.setParameter("accountId", accountId)
					.list();
			
		} catch (Exception e) {
			
			throw new RuntimeException("Unable to fetch transaction history..!",e);
			
		}finally {
			session.close();
		}
	}
	
	
	
	

	@Override
	public List<TransactionHistory> getAllTransactions() {
		
		Session session = Connection.getSessionFactory().openSession();
		
		try {
			return session.createQuery(
				"FROM TransactionHistory ORDER BY transactionDate DESC",
				TransactionHistory.class).list();
			
		} catch (Exception e) {
		
			throw new RuntimeException("Unable to fetch all Transactions",e);
			
		}finally {
			session.close();
			}
		
	
		
	}

	
}

