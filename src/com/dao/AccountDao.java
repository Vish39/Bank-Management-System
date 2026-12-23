package com.dao;

import java.util.List;

import com.model.Account;

public interface AccountDao {
	
	void saveAccount(Account account);
	
	Account getAccountByNumber(String accountNumber);
	
	Account getAccountById(int accountId);
	
	List<Account> getAccountsByUserId(int userId);
	
	List<Account> getAllAccount();
	
	void updateAccount(Account account);
	
	

}
