package com.controller;

import java.util.List;
import java.util.Scanner;

import com.model.User;
import com.model.Account;
import com.model.TransactionHistory;

import com.service.AdminService;
import com.serviceImpl.AdminServiceImpl;

import com.util.SessionManager;

public class AdminController {

    private AdminService adminService = new AdminServiceImpl();

    public void showAdminMenu(Scanner sc, int adminId) {

        while (true) {

            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. View All Users");
            System.out.println("2. Search User");
            System.out.println("3. View All Accounts");
            System.out.println("4. Search Account");
            System.out.println("5. Block Account");
            System.out.println("6. Activate Account");
            System.out.println("7. Close Account");
            System.out.println("8. View All Transactions");
            System.out.println("9. Logout");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        List<User> users = adminService.getAllUsers(adminId);

                        for (User user : users) {

                            System.out.println("\nUser ID: " + user.getUserId());
                            System.out.println("Name: " + user.getName());
                            System.out.println("Email: " + user.getEmail());
                            System.out.println("Mobile: " + user.getMobile());
                            System.out.println("Role: " + user.getRole());
                        }

                        break;

                    case 2:

                        System.out.print("Enter User Email: ");
                        String email = sc.nextLine();

                        User user = adminService.searchUser(email, adminId);

                        System.out.println("\nUser ID: " + user.getUserId());
                        System.out.println("Name: " + user.getName());
                        System.out.println("Email: " + user.getEmail());
                        System.out.println("Mobile: " + user.getMobile());
                        System.out.println("Role: " + user.getRole());

                        break;

                    case 3:

                        List<Account> accounts =
                                adminService.getAllAccounts(adminId);

                        for (Account account : accounts) {

                            System.out.println("\nAccount Number: "
                                    + account.getAccountNumber());

                            System.out.println("Account Type: "
                                    + account.getAccountType());

                            System.out.println("Balance: "
                                    + account.getBalance());

                            System.out.println("Status: "
                                    + account.getAccountStatus());

                            System.out.println("Owner: "
                                    + account.getUser().getName());
                        }

                        break;

                    case 4:

                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        Account account =
                                adminService.searchAccount(accountNumber, adminId);

                        System.out.println("\nAccount Number: "
                                + account.getAccountNumber());

                        System.out.println("Account Type: "
                                + account.getAccountType());

                        System.out.println("Balance: "
                                + account.getBalance());

                        System.out.println("Status: "
                                + account.getAccountStatus());

                        System.out.println("Owner: "
                                + account.getUser().getName());

                        break;

                    case 5:

                        System.out.print("Enter Account Number: ");
                        String blockNumber = sc.nextLine();

                        adminService.blockAccount(blockNumber, adminId);

                        System.out.println("Account Blocked Successfully!");

                        break;

                    case 6:

                        System.out.print("Enter Account Number: ");
                        String activateNumber = sc.nextLine();

                        adminService.activateAccount(activateNumber, adminId);

                        System.out.println("Account Activated Successfully!");

                        break;

                    case 7:

                        System.out.print("Enter Account Number: ");
                        String closeNumber = sc.nextLine();

                        adminService.closeAccount(closeNumber, adminId);

                        System.out.println("Account Closed Successfully!");

                        break;

                    case 8:

                        List<TransactionHistory> transactions =
                                adminService.getAllTransactions(adminId);

                        for (TransactionHistory transaction : transactions) {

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

                            System.out.println("Account Number: "
                                    + transaction.getAccount().getAccountNumber());
                        }

                        break;

                    case 9:

                        SessionManager.logout();

                        System.out.println("Admin Logged Out Successfully!");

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