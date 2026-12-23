package com.email;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailSender {

    public static void sendEmail(String to, String subject, String html) {

        try {

            String username = System.getenv("GMAIL_USERNAME");
            String password = System.getenv("GMAIL_APP_PASSWORD");

            if (username == null || password == null) {
                throw new RuntimeException("Gmail credentials not found!");
            }

            Properties properties = new Properties();

            properties.put("mail.smtp.host", "smtp.gmail.com");
            properties.put("mail.smtp.port", "587");
            properties.put("mail.smtp.auth", "true");
            properties.put("mail.smtp.starttls.enable", "true");

            properties.put("mail.smtp.connectiontimeout", "10000");
            properties.put("mail.smtp.timeout", "10000");
            properties.put("mail.smtp.writetimeout", "10000");

            Session session = Session.getInstance(
                    properties,
                    new Authenticator() {
                        @Override
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(username, password);
                        }
                    }
            );

            MimeMessage message = new MimeMessage(session);

            message.setFrom(new InternetAddress(username));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(to)
            );

            message.setSubject(subject, "UTF-8");

            message.setContent(html, "text/html; charset=UTF-8");

            Transport.send(message);

            System.out.println("Email Sent Successfully!");

        } catch (Exception e) {

            throw new RuntimeException(
                    "Email Sending Failed: " + e.getMessage(), e
            );
        }
    }
}