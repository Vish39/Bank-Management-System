package com.test;

public class TestEmailConfig {

    public static void main(String[] args) {

        String email = System.getenv("GMAIL_USERNAME");
        String password = System.getenv("GMAIL_APP_PASSWORD");

        if (email != null && !email.isEmpty()
                && password != null && !password.isEmpty()) {

            System.out.println("Gmail Configuration Found!");

        } else {
            System.out.println("Gmail Configuration Missing!");
        }
    }
}