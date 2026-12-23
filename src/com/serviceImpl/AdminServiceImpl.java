package com.serviceImpl;

import java.math.BigDecimal;
import java.util.List;

import com.dao.UserDao;
import com.dao.AccountDao;
import com.dao.TransactionDao;

import com.daoImpl.UserDaoImpl;
import com.daoImpl.AccountDaoImpl;
import com.daoImpl.TransactionDaoImpl;

import com.enums.Role;
import com.enums.AccountStatus;

import com.model.User;
import com.model.Account;
import com.model.TransactionHistory;

import com.service.AdminService;

public class AdminServiceImpl implements AdminService {

    private UserDao userDao = new UserDaoImpl();
    private AccountDao accountDao = new AccountDaoImpl();
    private TransactionDao transactionDao = new TransactionDaoImpl();

    // Verify admin access
    private void checkAdmin(int adminId) {

        User admin = userDao.getUserById(adminId);

        if (admin == null) {
            throw new RuntimeException("Admin not found!");
        }

        if (admin.getRole() != Role.ADMIN) {
            throw new RuntimeException("Access Denied! Admin only.");
        }
    }

    // Display all users
    @Override
    public List<User> getAllUsers(int adminId) {

        checkAdmin(adminId);

        return userDao.getAllUsers();
    }

    // Search user by email
    @Override
    public User searchUser(String email, int adminId) {

        checkAdmin(adminId);

        User user = userDao.getUserByEmail(email);

        if (user == null) {
            throw new RuntimeException("User not found!");
        }

        return user;
    }

    // Display all accounts
    @Override
    public List<Account> getAllAccounts(int adminId) {

        checkAdmin(adminId);

        return accountDao.getAllAccount();
    }

    // Search account by account number
    @Override
    public Account searchAccount(String accountNumber, int adminId) {

        checkAdmin(adminId);

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        return account;
    }

    // Block account
    @Override
    public void blockAccount(String accountNumber, int adminId) {

        checkAdmin(adminId);

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        if (account.getAccountStatus() == AccountStatus.CLOSED) {
            throw new RuntimeException("Closed account cannot be blocked!");
        }

        account.setAccountStatus(AccountStatus.BLOCKED);

        accountDao.updateAccount(account);
    }

    // Activate account
    @Override
    public void activateAccount(String accountNumber, int adminId) {

        checkAdmin(adminId);

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        if (account.getAccountStatus() == AccountStatus.CLOSED) {
            throw new RuntimeException("Closed account cannot be activated!");
        }

        account.setAccountStatus(AccountStatus.ACTIVE);

        accountDao.updateAccount(account);
    }

    // Close account safely
    @Override
    public void closeAccount(String accountNumber, int adminId) {

        checkAdmin(adminId);

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new RuntimeException(
                    "Account cannot be closed! Balance must be zero.");
        }

        account.setAccountStatus(AccountStatus.CLOSED);

        accountDao.updateAccount(account);
    }

    // Display all transactions
    @Override
    public List<TransactionHistory> getAllTransactions(int adminId) {

        checkAdmin(adminId);

        return transactionDao.getAllTransactions();
    }
}