package com.dao;

import java.util.List;

import com.model.User;

public interface UserDao {
	
	void saveUser(User user);
	
	User getUserByEmail(String email);
	
	User getUserById(int userId);
	
	List<User> getAllUsers();

}
