package com.lms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lms.pojo.AssignBook;
import com.lms.pojo.Dashboard;
import com.lms.service.DashboardService;
import com.lms.userserviceImpl.DashboardServiceImpl;

@WebServlet("/DashboardController")
public class DashboardController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public DashboardController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if (action != null && "dashboard".equalsIgnoreCase(action)) {

			DashboardService dashboardService = new DashboardServiceImpl();

			// Dashboard Statistics
			Dashboard dashboard = dashboardService.getDashboardData();

			// Recently Issued Books
			List<AssignBook> issuedBookList = dashboardService.getRecentIssuedBooks();

			if (issuedBookList != null) {
				System.out.println("Issued Books Size = " + issuedBookList.size());
			} else {
				System.out.println("Issued Books Size = 0");
			}

			// Sidebar Active Menu
			request.setAttribute("activePage", "dashboard");

			// Dashboard Data
			request.setAttribute("dashboard", dashboard);
			request.setAttribute("issuedBookList", issuedBookList);

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/dashboard.jsp");

			dispatcher.forward(request, response);

		} else {

			response.sendRedirect(request.getContextPath() + "/AuthenticationController?action=login");

		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}

}