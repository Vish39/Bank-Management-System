package com.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.enums.AccountType;
import com.model.Account;
import com.model.TransactionHistory;
import com.service.AccountService;
import com.serviceImpl.AccountServiceImpl;
import com.util.SessionManager;

public class UserController {
	
	private AccountService accountService = new AccountServiceImpl();
	
	public void showUserMenu(Scanner sc, int userId) {
		
		
		while(true) {
			
			    System.out.println("\n===== USER DASHBOARD =====");
		        System.out.println("1. Create Account");
		        System.out.println("2. View My Accounts");
		        System.out.println("3. Check Balance");
		        System.out.println("4. Deposit Money");
		        System.out.println("5. Withdraw Money");
		        System.out.println("6. Transfer Money");
		        System.out.println("7. Transaction History");
		        System.out.println("8. Logout");
		        
		        System.out.print("Enter your choice: ");
		        int choice = sc.nextInt();
		        sc.nextLine();
		        
		        
		        try {
		        	
		        	switch(choice) {
		        	
		        	case 1:
		        		
		        		System.out.println("1.SAVINGS");
		        		System.out.println("2. CURRENT");
		        		
		        		System.out.println("Select Account Type: ");
		        		int type = sc.nextInt();
		        		sc.nextLine();
		        		
		        		AccountType accountType;
		        		
		        		if(type == 1) {
		        			accountType = AccountType.SAVINGS;
		        		}
		        		else if(type == 2 ) {
		        			accountType = AccountType.CURRENT;
		        		}
		        		else {
		        			System.out.println("invalid account type..!");
		        			break;
		        		}
		        		
		        		accountService.createAccount(userId, accountType);
		        		
		        		System.out.println("Account created Successfully...!");
		        		
		        		break;
		        		
		        		
		        	case 2:
		        		
		        		List<Account> accounts = accountService.getMyAccount(userId);
		        		
		        		if(accounts.isEmpty()) {
		        			System.out.println("No Accounts Found...!");
		        		}
		        		else {
		        			
		        			for(Account account : accounts) { 
		        				
		        				System.out.println("\nAccount Number:"
		        				            + account.getAccountNumber());
		        				
		        				 System.out.println("Account Type: "
		                                    + account.getAccountType());

		                            System.out.println("Balance: "
		                                    + account.getBalance());

		                            System.out.println("Status: "
		                                    + account.getAccountStatus());
		        			}
		        		}
		        		break;
		        		
		        	case 3:

	                    System.out.print("Enter Account Number: ");
	                    String balanceAccount = sc.nextLine();

	                    BigDecimal balance =
	                            accountService.checkBalance(balanceAccount, userId);

	                    System.out.println("Available Balance: " + balance);

	                    break;
	                    
		        	 case 4:

		                    System.out.print("Enter Account Number: ");
		                    String depositAccount = sc.nextLine();

		                    System.out.print("Enter Amount: ");
		                    BigDecimal depositAmount = sc.nextBigDecimal();
		                    sc.nextLine();

		                    accountService.deposit(
		                            depositAccount, depositAmount, userId);

		                    System.out.println("Money Deposited Successfully!");

		                    break;

		                case 5:

		                    System.out.print("Enter Account Number: ");
		                    String withdrawAccount = sc.nextLine();

		                    System.out.print("Enter Amount: ");
		                    BigDecimal withdrawAmount = sc.nextBigDecimal();
		                    sc.nextLine();

		                    accountService.withdraw(
		                            withdrawAccount, withdrawAmount, userId);

		                    System.out.println("Money Withdrawn Successfully!");

		                    break;

		                case 6:

		                    System.out.print("Enter Your Account Number: ");
		                    String fromAccount = sc.nextLine();

		                    System.out.print("Enter Receiver Account Number: ");
		                    String toAccount = sc.nextLine();

		                    System.out.print("Enter Amount: ");
		                    BigDecimal transferAmount = sc.nextBigDecimal();
		                    sc.nextLine();

		                    accountService.transfer(
		                            fromAccount, toAccount, transferAmount, userId);

		                    System.out.println("Money Transferred Successfully!");

		                    break;

		                case 7:

		                    System.out.print("Enter Account Number: ");
		                    String historyAccount = sc.nextLine();

		                    List<TransactionHistory> history =
		                            accountService.getTransactionHistory(
		                                    historyAccount, userId);

		                    if (history.isEmpty()) {
		                        System.out.println("No Transactions Found!");
		                    } 
		                    else {

		                        for (TransactionHistory transaction : history) {

		                            System.out.println("\nTransaction ID: "
		                                    + transaction.getTransactionId());

		                            System.out.println("Type: "
		                                    + transaction.getTransactionType());

		                            System.out.println("Amount: "
		                                    + transaction.getAmount());

		                            System.out.println("Balance After: "
		                                    + transaction.getBalanceAfter());

		                            System.out.println("Date: "
		                                    + transaction.getTransactionDate());
		                        }
		                    }

		                    break;

		                case 8:

		                    SessionManager.logout();

		                    System.out.println("Logged Out Successfully!");

		                    return;

		                default:

		                    System.out.println("Invalid Choice!");
		            }

		        } 
		        catch (Exception e) {

		            System.out.println("Error: " + e.getMessage());
		        }
		    }
		}
		        	
			
		
	}
	

