package com.lms.controller;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lms.pojo.User;
import com.lms.service.UserService;
import com.lms.userserviceImpl.UserServiceImpl;

@WebServlet("/UserController")
public class UserController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public UserController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		UserService userService = new UserServiceImpl();
// show addUser

		if ("showAddUser".equalsIgnoreCase(action)) {

			request.setAttribute("activePage", "addUser");

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/addUser.jsp");

			dispatcher.forward(request, response);
			return;

		}

		// ADD USER

		else if ("addUser".equalsIgnoreCase(action)) {

			String firstName = request.getParameter("firstName");
			String lastName = request.getParameter("lastName");
			String email = request.getParameter("email");
			String phoneNo = request.getParameter("phone");
			String address = request.getParameter("address");

			User user = new User();

			user.setFirstName(firstName);
			user.setLastName(lastName);
			user.setEmail(email);
			user.setPhoneNo(phoneNo);
			user.setAddress(address);
			user.setRole("USER");

			System.out.println("========== USER FORM ==========");
			System.out.println("First Name : " + firstName);
			System.out.println("Last Name  : " + lastName);
			System.out.println("Email      : " + email);
			System.out.println("Phone      : " + phoneNo);
			System.out.println("Address    : " + address);
			System.out.println("================================");

			String randomPassword = UUID.randomUUID().toString().replace("-", "").substring(0, 8);

			user.setPassword(randomPassword);

			boolean addFlag = userService.addUser(user);

			if (addFlag) {

				request.setAttribute("activePage", "addUser");

				request.setAttribute("successMessage", "User added successfully.");

				request.setAttribute("generatedPassword", randomPassword);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/addUser.jsp");

				dispatcher.forward(request, response);
				return;

			} else {

				request.setAttribute("activePage", "addUser");

				request.setAttribute("errorMessage", "Unable to add user.");

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/addUser.jsp");

				dispatcher.forward(request, response);
				return;

			}

		}

		else if ("allUserList".equalsIgnoreCase(action)) {

			List<User> userList = userService.getAllUserList();

			request.setAttribute("activePage", "users");
			request.setAttribute("userList", userList);

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/userList.jsp");

			dispatcher.forward(request, response);
			return;

		}

		else if ("viewUser".equalsIgnoreCase(action)) {

			long userId = Long.parseLong(request.getParameter("userId"));

			System.out.println("View User ID = " + userId);

			User user = userService.getUserById(userId);

			System.out.println("User Object = " + user);

			if (user != null) {

				request.setAttribute("activePage", "users");
				request.setAttribute("user", user);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/editUser.jsp");

				dispatcher.forward(request, response);
				return;

			} else {

				System.out.println("User Not Found");

				request.setAttribute("activePage", "users");
				request.setAttribute("errorMessage", "User not found.");

				List<User> userList = userService.getAllUserList();

				request.setAttribute("userList", userList);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/userList.jsp");

				dispatcher.forward(request, response);
				return;

			}

		}

		// UPDATE USER
		else if ("updateUser".equalsIgnoreCase(action)) {

			long userId = Long.parseLong(request.getParameter("userId"));

			String firstName = request.getParameter("firstName");
			String lastName = request.getParameter("lastName");
			String email = request.getParameter("email");
			String phone = request.getParameter("phone");
			String address = request.getParameter("address");
			String role = request.getParameter("role");

			User user = new User();

			user.setUserId(userId);
			user.setFirstName(firstName);
			user.setLastName(lastName);
			user.setEmail(email);
			user.setPhoneNo(phone);
			user.setAddress(address);
			user.setRole(role);

			boolean flag = userService.updateUser(user);

			if (flag) {

				response.sendRedirect(request.getContextPath() + "/UserController?action=allUserList");

				return;

			} else {

				request.setAttribute("activePage", "users");
				request.setAttribute("errorMessage", "Unable to update user.");

				request.setAttribute("user", user);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/editUser.jsp");

				dispatcher.forward(request, response);

				return;

			}

		}

		else if ("deleteUser".equalsIgnoreCase(action)) {

			long userId = Long.parseLong(request.getParameter("userId"));

			System.out.println("Delete User ID = " + userId);

			// Check if user has issued books
			if (userService.hasIssuedBooks(userId)) {

				request.setAttribute("activePage", "users");

				request.setAttribute("errorMessage", "Cannot delete user because this user has book issue history.");

				List<User> userList = userService.getAllUserList();

				request.setAttribute("userList", userList);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/userList.jsp");

				dispatcher.forward(request, response);

				return;

			}

			boolean flag = userService.deleteUser(userId);

			if (flag) {

				response.sendRedirect(request.getContextPath() + "/UserController?action=allUserList");

				return;

			} else {

				request.setAttribute("activePage", "users");

				request.setAttribute("errorMessage", "Unable to delete user.");

				List<User> userList = userService.getAllUserList();

				request.setAttribute("userList", userList);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/userList.jsp");

				dispatcher.forward(request, response);

				return;

			}

		}

		else {

			response.sendRedirect(request.getContextPath() + "/UserController?action=allUserList");

			return;

		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}

}
