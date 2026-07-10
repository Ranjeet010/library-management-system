package com.lms.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.pojo.User;
import com.lms.service.UserService;
import com.lms.userserviceImpl.UserServiceImpl;

@WebServlet("/AuthenticationController")
public class AuthenticationController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public AuthenticationController() {
		super();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("checkLogin".equalsIgnoreCase(action)) {

			String username = request.getParameter("username");
			String password = request.getParameter("password");

			System.out.println("Username = " + username);
			System.out.println("Password = " + password);

			UserService userService = new UserServiceImpl();

			User user = userService.checkLogin(username, password);

			if (user != null) {

				// Create Session
				HttpSession session = request.getSession(true);

				session.setAttribute("loggedInUser", user);

				response.sendRedirect(request.getContextPath() + "/DashboardController?action=dashboard");

				return;

			} else {

				request.setAttribute("errorMessage", "Invalid username or password.");

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");

				dispatcher.forward(request, response);

				return;

			}

		}

		response.sendRedirect(request.getContextPath() + "/AuthenticationController");

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		// Show Login Page
		if (action == null || "login".equalsIgnoreCase(action)) {

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");

			dispatcher.forward(request, response);

			return;

		}

		// Logout
		else if ("logout".equalsIgnoreCase(action)) {

			HttpSession session = request.getSession(false);

			if (session != null) {

				session.invalidate();

			}

			response.sendRedirect(request.getContextPath() + "/AuthenticationController?action=login");

			return;

		}

		response.sendRedirect(request.getContextPath() + "/AuthenticationController?action=login");

	}

}