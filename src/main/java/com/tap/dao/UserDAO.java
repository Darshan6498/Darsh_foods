package com.tap.dao;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {
	
	 List<User> getAllUsers();
	 
	 void getUser(int id);
	
	 void addUser(User user);
	 
	 void updateUser(User user);
	 
	 void deleteUser(int id);
	 
	 
	    
;
	    
	    

}
