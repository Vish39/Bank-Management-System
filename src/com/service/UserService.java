package com.service;

import com.model.User;

public interface UserService {
	
	
	void registerUser(User user);
	
	User loginUser(String email, String password);
	
	void registerAdmin(User user, String invitationCode);

}
