package com.util;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Account;
import com.model.TransactionHistory;
import com.model.User;

public class Connection {
	
	private static SessionFactory sf;
	
	public static SessionFactory getSessionFactory() {
		
		if(sf == null) {
			
		 Configuration cfg = new Configuration();
		 
		 //DATABASE CONNECTION DETAILS
		 
		 cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
		 
		 
		 cfg.setProperty("hibernate.connection.url",
				    "jdbc:mysql://localhost:3306/bank_management_system?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true");		 
		  cfg.setProperty("hibernate.connection.username", "root");
          cfg.setProperty("hibernate.connection.password", "root");
          
          
          //HIBERNATE SETTINGS
          cfg.setProperty("hibernate.dialect",
                  "org.hibernate.dialect.MySQL8Dialect");

          cfg.setProperty("hibernate.hbm2ddl.auto", "update");
          cfg.setProperty("hibernate.show_sql", "true");
          cfg.setProperty("hibernate.format_sql", "true");

          // Register entity classes
          cfg.addAnnotatedClass(User.class);
          cfg.addAnnotatedClass(Account.class);
          cfg.addAnnotatedClass(TransactionHistory.class);

          sf = cfg.buildSessionFactory();
      }

      return sf;
  }

  public static void closeSessionFactory() {

      if (sf != null) {
          sf.close();
      }
          
		 
		}
	}


