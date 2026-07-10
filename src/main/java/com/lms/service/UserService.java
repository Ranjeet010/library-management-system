package com.lms.service;

import java.util.List;

import com.lms.pojo.User;

public interface UserService {
	User checkLogin(String username, String password);

	public boolean addUser(User user);

	public List<User> getAllUserList();

	User getUserById(long userId);

	boolean updateUser(User user);

	boolean deleteUser(long userId);

	public boolean hasIssuedBooks(long userId);
}
