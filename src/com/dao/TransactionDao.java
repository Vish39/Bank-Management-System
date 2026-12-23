package com.dao;

import java.util.List;

import com.model.TransactionHistory;

public interface TransactionDao {

    // Save transaction record
    void saveTransaction(TransactionHistory transaction);

    // Get transaction history of a particular account
    List<TransactionHistory> getTransactionsByAccountId(int accountId);

    // Get all transactions (Admin)
    List<TransactionHistory> getAllTransactions();

}