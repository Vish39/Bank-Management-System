package com.service;

import java.util.List;

import com.model.User;
import com.model.Account;
import com.model.TransactionHistory;

public interface AdminService {

    // View all registered users
    List<User> getAllUsers(int adminId);

    // Search user using email
    User searchUser(String email, int adminId);

    // View all bank accounts
    List<Account> getAllAccounts(int adminId);

    // Search account using account number
    Account searchAccount(String accountNumber, int adminId);

    // Block bank account
    void blockAccount(String accountNumber, int adminId);

    // Activate bank account
    void activateAccount(String accountNumber, int adminId);

    // Close bank account
    void closeAccount(String accountNumber, int adminId);

    // View all transactions
    List<TransactionHistory> getAllTransactions(int adminId);

}