
package com.lms.userserviceImpl;

import java.util.List;

import com.lms.dao.UserDao;
import com.lms.pojo.User;
import com.lms.service.UserService;

public class UserServiceImpl implements UserService {

	UserDao userDao = new com.lms.daoImpl.UserDaoImpl();

	public User checkLogin(String username, String password) {

		return userDao.checkLogin(username, password);
	}

	@Override
	public boolean addUser(User user) {
		// TODO Auto-generated method stub
		return userDao.addUser(user);
	}

	@Override
	public List<User> getAllUserList() {
		// TODO Auto-generated method stub
		return userDao.getAllUserList();
	}

	@Override
	public User getUserById(long userId) {

		return userDao.getUserById(userId);

	}

	@Override
	public boolean updateUser(User user) {

		return userDao.updateUser(user);

	}

	@Override
	public boolean deleteUser(long userId) {

		return userDao.deleteUser(userId);

	}

	@Override
	public boolean hasIssuedBooks(long userId) {

		return userDao.hasIssuedBooks(userId);

	}
}
