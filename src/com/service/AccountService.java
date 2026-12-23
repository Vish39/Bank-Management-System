package com.service;

import java.math.BigDecimal;
import java.util.List;

import com.enums.AccountType;
import com.model.Account;
import com.model.TransactionHistory;

public interface AccountService {
	
	
	 // Create new bank account
	void createAccount(int userId, AccountType accountType);

	//Display user accounts
	List<Account> getMyAccount(int userId);
	
	 // Check account balance
    BigDecimal checkBalance(String accountNumber, int userId);

    // Deposit money
    void deposit(String accountNumber, BigDecimal amount, int userId);

    // Withdraw money
    void withdraw(String accountNumber, BigDecimal amount, int userId);

    // Transfer money
    void transfer(String fromAccount, String toAccount,
                  BigDecimal amount, int userId);

    // View transaction history
    List<TransactionHistory> getTransactionHistory(
            String accountNumber, int userId);
    
    void changePassword(int userId, String oldPassword, String newPassword);
    
}
