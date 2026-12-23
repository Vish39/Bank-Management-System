package com.test;

import com.email.EmailSender;

public class TestEmail {

    public static void main(String[] args) {

        String recipient = "justreelitbaby@gmail.com";

        String subject = "Bank Management System - Test Email";

        String message =
                "<h2>Welcome!</h2>"
                + "<p>Your email integration is working successfully.</p>"
                + "<p>Bank Management System</p>";

        try {

            EmailSender.sendEmail(recipient, subject, message);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}