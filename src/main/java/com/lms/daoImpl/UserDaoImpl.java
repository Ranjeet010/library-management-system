package com.lms.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lms.dao.UserDao;
import com.lms.pojo.User;
import com.lms.util.DbUtil;

public class UserDaoImpl implements UserDao {

	@Override
	public User checkLogin(String username, String password) {

		ResultSet rs = null;
		Connection conn = null;
		PreparedStatement pstmnt = null;

		try {

			String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

			conn = DbUtil.getConnection();
			pstmnt = conn.prepareStatement(sql);

			pstmnt.setString(1, username);
			pstmnt.setString(2, password);

			rs = pstmnt.executeQuery();

			if (rs.next()) {

				User user = new User();

				user.setFirstName(rs.getString("first_name"));
				user.setLastName(rs.getString("last_name"));
				user.setEmail(rs.getString("email"));
				user.setAddress(rs.getString("address"));
				user.setPhoneNo(rs.getString("phone_no"));

				return user;
			}

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {

			try {

				if (rs != null)
					rs.close();

				if (pstmnt != null)
					pstmnt.close();

				if (conn != null)
					conn.close();

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return null;
	}

	@Override
	public boolean addUser(User user) {

		Connection conn = null;
		PreparedStatement preparedStatement = null;

		try {

			String sql = "INSERT INTO users " + "(first_name, last_name, email, password, role, phone_no, address) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

			conn = DbUtil.getConnection();

			preparedStatement = conn.prepareStatement(sql);

			preparedStatement.setString(1, user.getFirstName());
			preparedStatement.setString(2, user.getLastName());
			preparedStatement.setString(3, user.getEmail());
			preparedStatement.setString(4, user.getPassword());
			preparedStatement.setString(5, user.getRole());
			preparedStatement.setString(6, user.getPhoneNo());
			preparedStatement.setString(7, user.getAddress());

			int rowAffected = preparedStatement.executeUpdate();

			return rowAffected > 0;

		} catch (SQLException e) {

			e.printStackTrace();

		} finally {

			try {

				if (preparedStatement != null)
					preparedStatement.close();

				if (conn != null)
					conn.close();

			} catch (SQLException e) {

				e.printStackTrace();
			}
		}

		return false;
	}

	@Override
	public List<User> getAllUserList() {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		List<User> userList = new ArrayList<>();

		try {

			String sql = "SELECT * FROM users ORDER BY user_id DESC";

			conn = DbUtil.getConnection();

			ps = conn.prepareStatement(sql);

			rs = ps.executeQuery();

			while (rs.next()) {

				User user = new User();

				user.setUserId(rs.getLong("user_id"));
				user.setFirstName(rs.getString("first_name"));
				user.setLastName(rs.getString("last_name"));
				user.setEmail(rs.getString("email"));
				user.setPhoneNo(rs.getString("phone_no"));
				user.setAddress(rs.getString("address"));
				user.setRole(rs.getString("role"));

				userList.add(user);

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();

				if (conn != null)
					conn.close();

			} catch (Exception e) {

				e.printStackTrace();

			}

		}

		return userList;

	}

	@Override
	public User getUserById(long userId) {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		User user = null;

		try {

			conn = DbUtil.getConnection();

			String sql = "SELECT * FROM users WHERE user_id = ?";

			ps = conn.prepareStatement(sql);

			ps.setLong(1, userId);

			rs = ps.executeQuery();

			if (rs.next()) {

				user = new User();

				user.setUserId(rs.getLong("user_id"));
				user.setFirstName(rs.getString("first_name"));
				user.setLastName(rs.getString("last_name"));
				user.setEmail(rs.getString("email"));
				user.setPassword(rs.getString("password"));
				user.setRole(rs.getString("role"));
				user.setPhoneNo(rs.getString("phone_no"));
				user.setAddress(rs.getString("address"));

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();

				if (conn != null)
					conn.close();

			} catch (SQLException e) {

				e.printStackTrace();

			}

		}

		return user;

	}

	@Override
	public boolean updateUser(User user) {

		Connection conn = null;
		PreparedStatement ps = null;

		try {

			conn = DbUtil.getConnection();

			String sql = "UPDATE users " + "SET first_name=?, " + "last_name=?, " + "email=?, " + "phone_no=?, "
					+ "address=?, " + "role=? " + "WHERE user_id=?";

			ps = conn.prepareStatement(sql);

			ps.setString(1, user.getFirstName());
			ps.setString(2, user.getLastName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPhoneNo());
			ps.setString(5, user.getAddress());
			ps.setString(6, user.getRole());
			ps.setLong(7, user.getUserId());

			int row = ps.executeUpdate();

			if (row > 0) {

				return true;

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (ps != null)
					ps.close();

				if (conn != null)
					conn.close();

			} catch (SQLException e) {

				e.printStackTrace();

			}

		}

		return false;

	}

	@Override
	public boolean deleteUser(long userId) {

		Connection conn = null;
		PreparedStatement preparedStatement = null;

		try {

			String sql = "DELETE FROM users WHERE user_id=?";

			conn = DbUtil.getConnection();

			preparedStatement = conn.prepareStatement(sql);

			preparedStatement.setLong(1, userId);

			int row = preparedStatement.executeUpdate();

			if (row > 0) {

				return true;

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (preparedStatement != null)
					preparedStatement.close();

				if (conn != null)
					conn.close();

			} catch (Exception e) {

				e.printStackTrace();

			}

		}

		return false;

	}

	@Override
	public boolean hasIssuedBooks(long userId) {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			String sql = "SELECT COUNT(*) FROM book_issued WHERE user_id=?";

			conn = DbUtil.getConnection();

			ps = conn.prepareStatement(sql);

			ps.setLong(1, userId);

			rs = ps.executeQuery();

			if (rs.next()) {

				return rs.getInt(1) > 0;

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();

				if (conn != null)
					conn.close();

			} catch (Exception e) {

				e.printStackTrace();

			}

		}

		return false;

	}
}