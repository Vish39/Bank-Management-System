package com.serviceImpl;

import com.email.EmailSender;

import org.hibernate.Session;

import org.hibernate.Transaction;

import com.dao.TransactionDao;
import com.daoImpl.TransactionDaoImpl;

import com.util.Connection;
import com.util.PasswordUtil;
import com.model.TransactionHistory;
import com.enums.TransactionType;

import javax.persistence.LockModeType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import com.dao.AccountDao;
import com.dao.UserDao;
import com.daoImpl.AccountDaoImpl;
import com.daoImpl.UserDaoImpl;
import com.enums.AccountStatus;
import com.enums.AccountType;
import com.model.Account;
import com.model.TransactionHistory;
import com.model.User;
import com.service.AccountService;

public class AccountServiceImpl implements AccountService {

    private AccountDao accountDao = new AccountDaoImpl();
    private UserDao userDao = new UserDaoImpl();
    private TransactionDao transactionDao = new TransactionDaoImpl();

    // Generate unique account number
    private String generateAccountNumber() {

        Random random = new Random();

        String accountNumber;

        do {
            accountNumber = "100" + (10000000 + random.nextInt(90000000));
        } while (accountDao.getAccountByNumber(accountNumber) != null);

        return accountNumber;
    }

    // Create new bank account
    @Override
    public void createAccount(int userId, AccountType accountType) {

        User user = userDao.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("User not found!");
        }

        Account account = new Account();

        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(accountType);
        account.setBalance(BigDecimal.ZERO);
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setCreatedDate(LocalDateTime.now());
        account.setUser(user);

        accountDao.saveAccount(account);

        System.out.println("Bank account created successfully!");
        System.out.println("Account Number: " + account.getAccountNumber());
    }

    // Display user's accounts
    @Override
    public List<Account> getMyAccount(int userId) {

        return accountDao.getAccountsByUserId(userId);
    }

    // Check account balance
    @Override
    public BigDecimal checkBalance(String accountNumber, int userId) {

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        if (account.getUser().getUserId() != userId) {
            throw new RuntimeException("You cannot access this account!");
        }

        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Account is not active!");
        }

        return account.getBalance();
    }

    @Override
    public void deposit(String accountNumber, BigDecimal amount, int userId) {

        Session session = Connection.getSessionFactory().openSession();
        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            // Find account
            Account account = session.createQuery(
                    "FROM Account WHERE accountNumber = :number",
                    Account.class)
                    .setParameter("number", accountNumber)
                    .uniqueResult();

            if (account == null) {
                throw new RuntimeException("Account not found!");
            }

            // Check account ownership
            if (account.getUser().getUserId() != userId) {
                throw new RuntimeException("Unauthorized account access!");
            }

            // Check account status
            if (account.getAccountStatus() != AccountStatus.ACTIVE) {
                throw new RuntimeException("Account is not active!");
            }

            // Validate amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Deposit amount must be greater than zero!");
            }

            // Update balance
            BigDecimal newBalance = account.getBalance().add(amount);

            account.setBalance(newBalance);

            // Create transaction history
            TransactionHistory history = new TransactionHistory();

            history.setTransactionType(TransactionType.DEPOSIT);
            history.setAmount(amount);
            history.setBalanceAfter(newBalance);
            history.setTransactionDate(LocalDateTime.now());
            history.setAccount(account);

            session.save(history);

            tx.commit();
            
         // Send deposit confirmation email
            try {

                String email = account.getUser().getEmail();

                String subject = "Deposit Successful - Bank Management System";

                String message =
                        "<h2>Deposit Successful!</h2>"
                        + "<p>Hello " + account.getUser().getName() + ",</p>"
                        + "<p>Your deposit was successful.</p>"
                        + "<p><b>Account Number:</b> "
                        + account.getAccountNumber() + "</p>"
                        + "<p><b>Deposited Amount:</b> INR"
                        + amount + "</p>"
                        + "<p><b>Available Balance:</b> INR"
                        + account.getBalance() + "</p>"
                        + "<h3>Thank you for banking with us!</h3>";

                EmailSender.sendEmail(email, subject, message);

            } catch (Exception e) {

                System.out.println("Deposit successful, but email failed: "
                        + e.getMessage());
            }

            System.out.println("Money deposited successfully!");
            System.out.println("New Balance: " + newBalance);

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            throw new RuntimeException("Deposit failed: " + e.getMessage(), e);

        } finally {

            session.close();
        }
    }

    
    //WithDraw
    @Override
    public void withdraw(String accountNumber, BigDecimal amount, int userId) {

        Session session = Connection.getSessionFactory().openSession();
        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            // Find account
            Account account = session.createQuery(
                    "FROM Account WHERE accountNumber = :number",
                    Account.class)
                    .setParameter("number", accountNumber)
                    .uniqueResult();

            if (account == null) {
                throw new RuntimeException("Account not found!");
            }

            // Check account ownership
            if (account.getUser().getUserId() != userId) {
                throw new RuntimeException("Unauthorized account access!");
            }

            // Check account status
            if (account.getAccountStatus() != AccountStatus.ACTIVE) {
                throw new RuntimeException("Account is not active!");
            }

            // Validate amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Withdrawal amount must be greater than zero!");
            }

            // Check available balance
            if (account.getBalance().compareTo(amount) < 0) {
                throw new RuntimeException("Insufficient balance!");
            }

            // Update balance
            BigDecimal newBalance = account.getBalance().subtract(amount);

            account.setBalance(newBalance);

            // Create transaction history
            TransactionHistory history = new TransactionHistory();

            history.setTransactionType(TransactionType.WITHDRAW);
            history.setAmount(amount);
            history.setBalanceAfter(newBalance);
            history.setTransactionDate(LocalDateTime.now());
            history.setAccount(account);

            session.save(history);

            tx.commit();
            
         // Send withdrawal confirmation email
            try {

                String email = account.getUser().getEmail();

                String subject = "Withdrawal Successful - Bank Management System";

                String message =
                        "<h2>Withdrawal Successful!</h2>"
                        + "<p>Hello " + account.getUser().getName() + ",</p>"
                        + "<p>Your withdrawal was successful.</p>"
                        + "<p><b>Account Number:</b> "
                        + account.getAccountNumber() + "</p>"
                        + "<p><b>Withdrawn Amount:</b> INR"
                        + amount + "</p>"
                        + "<p><b>Available Balance:</b> INR"
                        + account.getBalance() + "</p>"
                        + "<h3>Thank you for banking with us!</h3>";

                EmailSender.sendEmail(email, subject, message);

            } catch (Exception e) {

                System.out.println("Withdrawal successful, but email failed: "
                        + e.getMessage());
            }

            System.out.println("Money withdrawn successfully!");
            System.out.println("Remaining Balance: " + newBalance);

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            throw new RuntimeException("Withdrawal failed: " + e.getMessage(), e);

        } finally {

            session.close();
        }
    }

    
    
    
    // Transfer - 
    @Override
    public void transfer(String fromAccount, String toAccount,
                         BigDecimal amount, int userId) {

        Session session = Connection.getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            // Find sender account
            Account sender = session.createQuery(
                    "FROM Account WHERE accountNumber = :number",
                    Account.class)
                    .setParameter("number", fromAccount)
                    .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                    .uniqueResult();

            if (sender == null) {
                throw new RuntimeException("Sender account not found!");
            }

            // Check sender ownership
            if (sender.getUser().getUserId() != userId) {
                throw new RuntimeException("You cannot access this account!");
            }

            // Find receiver account
            Account receiver = session.createQuery(
                    "FROM Account WHERE accountNumber = :number",
                    Account.class)
                    .setParameter("number", toAccount)
                    .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                    .uniqueResult();

            if (receiver == null) {
                throw new RuntimeException("Receiver account not found!");
            }

            // Prevent transferring to the same account
            if (sender.getAccountId() == receiver.getAccountId()) {
                throw new RuntimeException("Cannot transfer to the same account!");
            }

            // Check account status
            if (sender.getAccountStatus() != AccountStatus.ACTIVE ||
                receiver.getAccountStatus() != AccountStatus.ACTIVE) {

                throw new RuntimeException("One of the accounts is not active!");
            }

            // Validate amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Transfer amount must be greater than zero!");
            }

            // Check sender balance
            if (sender.getBalance().compareTo(amount) < 0) {
                throw new RuntimeException("Insufficient balance!");
            }

            // Calculate new balances
            BigDecimal senderBalance =
                    sender.getBalance().subtract(amount);

            BigDecimal receiverBalance =
                    receiver.getBalance().add(amount);

            // Update both accounts
            sender.setBalance(senderBalance);
            receiver.setBalance(receiverBalance);

            // Sender transaction history
            TransactionHistory senderHistory = new TransactionHistory();

            senderHistory.setTransactionType(TransactionType.TRANSFER);
            senderHistory.setAmount(amount);
            senderHistory.setBalanceAfter(senderBalance);
            senderHistory.setTransactionDate(LocalDateTime.now());
            senderHistory.setAccount(sender);

            // Receiver transaction history
            TransactionHistory receiverHistory = new TransactionHistory();

            receiverHistory.setTransactionType(TransactionType.TRANSFER);
            receiverHistory.setAmount(amount);
            receiverHistory.setBalanceAfter(receiverBalance);
            receiverHistory.setTransactionDate(LocalDateTime.now());
            receiverHistory.setAccount(receiver);

            // Save both transaction records
            session.save(senderHistory);
            session.save(receiverHistory);

            // Commit everything together
            tx.commit();
            
            
         // Send email to sender
            try {

                String senderEmail = sender.getUser().getEmail();

                String senderSubject = "Money Transfer Successful";

                String senderMessage =
                        "<h2>Money Transfer Successful!</h2>"
                        + "<p>Hello " + sender.getUser().getName() + ",</p>"
                        + "<p>Your money transfer was successful.</p>"
                        + "<p><b>From Account:</b> " + fromAccount + "</p>"
                        + "<p><b>To Account:</b> " + toAccount + "</p>"
                        + "<p><b>Transferred Amount:</b> INR " + amount + "</p>"
                        + "<p><b>Remaining Balance:</b> INR " + senderBalance + "</p>";

                EmailSender.sendEmail(
                        senderEmail, senderSubject, senderMessage);

            } catch (Exception e) {
                System.out.println("Sender email failed: " + e.getMessage());
            }


            // Send email to receiver
            try {

                String receiverEmail = receiver.getUser().getEmail();

                String receiverSubject = "Money Received Successfully";

                String receiverMessage =
                        "<h2>Money Received!</h2>"
                        + "<p>Hello " + receiver.getUser().getName() + ",</p>"
                        + "<p>You have received money successfully.</p>"
                        + "<p><b>From Account:</b> " + fromAccount + "</p>"
                        + "<p><b>To Account:</b> " + toAccount + "</p>"
                        + "<p><b>Received Amount:</b> INR " + amount + "</p>"
                        + "<p><b>Available Balance:</b> INR " + receiverBalance + "</p>";

                EmailSender.sendEmail(
                        receiverEmail, receiverSubject, receiverMessage);

            } catch (Exception e) {
                System.out.println("Receiver email failed: " + e.getMessage());
            }

            System.out.println("Money transferred successfully!");
            System.out.println("Sender Remaining Balance: " + senderBalance);
            System.out.println("Receiver New Balance: " + receiverBalance);

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            throw new RuntimeException("Transfer failed: " + e.getMessage(), e);

        } finally {

            session.close();
        }
    }
    
    
    
    
    

    // Transaction history 
    @Override
    public List<TransactionHistory> getTransactionHistory(
            String accountNumber, int userId) {

        // Find account
        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new RuntimeException("Account not found!");
        }

        // Verify account ownership
        if (account.getUser().getUserId() != userId) {
            throw new RuntimeException("You cannot access this account!");
        }

        // Fetch transaction history
        return transactionDao.getTransactionsByAccountId(
                account.getAccountId());
    }

    
    
    
    
	@Override
	public void changePassword(int userId, String oldPassword, String newPassword) {
		
		User user = userDao.getUserById(userId);
		
		if(user == null) {
			
			throw new RuntimeException("User not Found");
		}
		
		if(!PasswordUtil.checkPassword(oldPassword, user.getPassword())) {
		throw new RuntimeException("Current password is incorrect..!");	
		}
		
		
		if(PasswordUtil.checkPassword(newPassword, user.getPassword())) {
			throw new RuntimeException("New Password must be differnt...!");
		}
		
		
		
		
		user.setPassword(PasswordUtil.hashPassword(newPassword));
		
		userDao.saveUser(user);
		
		System.out.println("Password changed Successfully...!!");
		
		
		//Email PART
		
		try {
			
			String subject = "Password Changed Successfully...!";
			
			String message= 
					 "<h2>Password Changed</h2>"
				                + "<p>Hello " + user.getName() + ",</p>"
				                + "<p>Your bank account login password was changed successfully.</p>"
				                + "<p>If you did not make this change, please contact your bank administrator.</p>";
			
		} catch (Exception e) {
			System.out.println("Password changed, but email FAILED....!" + e.getMessage());
		}
	
		
	}
}