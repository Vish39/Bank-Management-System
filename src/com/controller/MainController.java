package com.controller;

import java.util.Scanner;

import com.enums.Role;
import com.model.User;

import com.service.UserService;
import com.serviceImpl.UserServiceImpl;

import com.util.SessionManager;
import com.util.Connection;

public class MainController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserServiceImpl();

        UserController userController = new UserController();
        AdminController adminController = new AdminController();

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. User Registration");
            System.out.println("2. Admin Registration");
            System.out.println("3. Login");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    User user = new User();

                    System.out.print("Enter Name: ");
                    user.setName(sc.nextLine());

                    System.out.print("Enter Email: ");
                    user.setEmail(sc.nextLine());

                    System.out.print("Enter Mobile: ");
                    user.setMobile(sc.nextLine());

                    System.out.print("Enter Password: ");
                    user.setPassword(sc.nextLine());

                    try {
                        userService.registerUser(user);
                        System.out.println("User Registration Successful!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 2:
                    User admin = new User();

                    System.out.print("Enter Name: ");
                    admin.setName(sc.nextLine());

                    System.out.print("Enter Email: ");
                    admin.setEmail(sc.nextLine());

                    System.out.print("Enter Mobile: ");
                    admin.setMobile(sc.nextLine());

                    System.out.print("Enter Password: ");
                    admin.setPassword(sc.nextLine());

                    System.out.print("Enter Admin Invitation Code: ");
                    String invitationCode = sc.nextLine();

                    try {
                        userService.registerAdmin(admin, invitationCode);
                        System.out.println("Admin Registration Successful!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 3:
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    try {
                        User loggedInUser =
                                userService.loginUser(email, password);

                        SessionManager.login(loggedInUser.getUserId());

                        System.out.println("\nLogin Successful!");

                        if (loggedInUser.getRole() == Role.ADMIN) {

                            System.out.println("Welcome Admin!");

                            adminController.showAdminMenu(
                                    sc, loggedInUser.getUserId());

                        } else {

                            System.out.println(
                                    "Welcome " + loggedInUser.getName() + "!");

                            userController.showUserMenu(
                                    sc, loggedInUser.getUserId());
                        }

                    } catch (Exception e) {
                        System.out.println("Login Failed: " + e.getMessage());
                    }

                    break;

                case 4:
                    SessionManager.logout();

                    System.out.println(
                            "Thank you for using Bank Management System!");

                    sc.close();
                    Connection.closeSessionFactory();
                    System.exit(0);

                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}