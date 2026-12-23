package com.serviceImpl;

import com.email.EmailSender;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import com.dao.UserDao;
import com.daoImpl.UserDaoImpl;
import com.enums.Role;
import com.model.User;
import com.service.UserService;
import com.util.PasswordUtil;

public class UserServiceImpl implements UserService{

	
	private UserDao userDao = new UserDaoImpl();
	
	@Override
	public void registerUser(User user) {

	    if (userDao.getUserByEmail(user.getEmail()) != null) {
	        throw new RuntimeException("Email already registered!");
	    }

	    user.setPassword(
	            PasswordUtil.hashPassword(user.getPassword()));

	    user.setRole(Role.USER);

	    userDao.saveUser(user);

	    // Send welcome email
	    try {

	        String subject = "Welcome to Bank Management System";

	        String message =
	                "<h2>Welcome " + user.getName() + "!</h2>"
	                + "<p>Your bank account registration was successful.</p>"
	                + "<p>Thank you for joining us.</p>"
	                + "<h3>Bank Management System</h3>";

	        EmailSender.sendEmail(
	                user.getEmail(), subject, message);

	    } catch (Exception e) {

	        System.out.println(
	                "Registration successful, but welcome email failed: "
	                + e.getMessage());
	    }
	}

	
	
	
	//LOGIN USER.....
	@Override
	public User loginUser(String email, String password) {
		
		//find user using email
		User user = userDao.getUserByEmail(email);
		
		if(user == null) {
			throw new RuntimeException("USer not found....!");
		}
		
		//Checkk password
		boolean isPasswordCorrect = PasswordUtil.checkPassword(password,user.getPassword());
		
		if(!isPasswordCorrect) {
			throw new RuntimeException("Invalid password..!");
		}
		
		System.out.println("Login successfuly...!");
		
		return user;
		
				
		
	}




	@Override
	public void registerAdmin(User user, String invitationCode) {
		
		  String secretCode = System.getenv("BANK_ADMIN_INVITATION_CODE");

		    if (secretCode == null || secretCode.isEmpty()) {
		        throw new RuntimeException(
		                "Admin registration is not configured!");
		    }

		    if (invitationCode == null ||
		            !MessageDigest.isEqual(
		                    secretCode.getBytes(StandardCharsets.UTF_8),
		                    invitationCode.getBytes(StandardCharsets.UTF_8))) {

		        throw new RuntimeException("Invalid Admin Invitation Code!");
		    }

		    if (userDao.getUserByEmail(user.getEmail()) != null) {
		        throw new RuntimeException("Email already registered!");
		    }

		    user.setPassword(PasswordUtil.hashPassword(user.getPassword()));

		    user.setRole(Role.ADMIN);

		    userDao.saveUser(user);
		
	}

}
