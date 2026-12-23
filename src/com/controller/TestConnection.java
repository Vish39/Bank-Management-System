package com.controller;

import org.hibernate.SessionFactory;

import com.util.Connection;

public class TestConnection {

    public static void main(String[] args) {

        SessionFactory sf = null;

        try {

            sf = Connection.getSessionFactory();

            System.out.println("================================");
            System.out.println("Hibernate Connected Successfully!");
            System.out.println("Database Connection Working!");
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        } finally {

            if (sf != null) {
                sf.close();
            }
        }
    }
}