package com.lms.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lms.pojo.AssignBook;
import com.lms.pojo.Book;
import com.lms.pojo.User;
import com.lms.service.AssignBookService;
import com.lms.userserviceImpl.AssignBookServiceImpl;

@WebServlet("/AssignBookController")
public class AssignBookController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public AssignBookController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		AssignBookService assignBookService = new AssignBookServiceImpl();

		// Show Assign Book Page

		if ("showAssignBook".equalsIgnoreCase(action)) {

			List<Book> bookList = assignBookService.getAvailableBooks();

			List<User> userList = assignBookService.getAllUsers();

			request.setAttribute("bookList", bookList);
			request.setAttribute("userList", userList);

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/assignBook.jsp");

			dispatcher.forward(request, response);
		}

		else if ("assignBook".equalsIgnoreCase(action)) {

			long bookId = Long.parseLong(request.getParameter("bookId"));

			long userId = Long.parseLong(request.getParameter("userId"));

			Date issueDate = Date.valueOf(request.getParameter("issueDate"));

			Date dueDate = Date.valueOf(request.getParameter("dueDate"));

			String remarks = request.getParameter("remarks");

			AssignBook assignBook = new AssignBook();

			assignBook.setBookId(bookId);
			assignBook.setUserId(userId);
			assignBook.setIssueDate(issueDate);
			assignBook.setDueDate(dueDate);
			assignBook.setRemarks(remarks);
			assignBook.setStatus("ISSUED");

			boolean flag = assignBookService.assignBook(assignBook);

			if (flag) {

				response.sendRedirect("AssignBookController?action=issuedBookList");

			} else {

				request.setAttribute("errorMessage", "Unable to assign book.");

				List<Book> bookList = assignBookService.getAvailableBooks();

				List<User> userList = assignBookService.getAllUsers();

				request.setAttribute("bookList", bookList);
				request.setAttribute("userList", userList);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/assignBook.jsp");

				dispatcher.forward(request, response);
			}
		}

		// Show Issued Books
		else if ("issuedBookList".equalsIgnoreCase(action)) {

			List<AssignBook> issuedBookList = assignBookService.getIssuedBookList();

			request.setAttribute("issuedBookList", issuedBookList);

			RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/returnBook.jsp");

			dispatcher.forward(request, response);
		}

		else if ("showReturnBook".equalsIgnoreCase(action)) {

			int issueId = Integer.parseInt(request.getParameter("issueId"));

			AssignBook assignBook = assignBookService.getIssueBookById(issueId);

			if (assignBook != null) {

				request.setAttribute("assignBook", assignBook);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/showReturnBook.jsp");

				dispatcher.forward(request, response);

			} else {

				response.sendRedirect("AssignBookController?action=issuedBookList");
			}
		}

		else if ("returnBook".equalsIgnoreCase(action)) {

			int issueId = Integer.parseInt(request.getParameter("issueId"));

			long bookId = Long.parseLong(request.getParameter("bookId"));

			boolean returnFlag = assignBookService.returnBook(issueId);

			boolean updateBookFlag = assignBookService.increaseAvailableCopies(bookId);

			if (returnFlag && updateBookFlag) {

				response.sendRedirect("AssignBookController?action=issuedBookList");

			} else {

				request.setAttribute("errorMessage", "Unable to return book.");

				List<AssignBook> issuedBookList = assignBookService.getIssuedBookList();

				request.setAttribute("issuedBookList", issuedBookList);

				RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/returnBook.jsp");

				dispatcher.forward(request, response);
			}
		}

		else {

			response.sendRedirect("AssignBookController?action=issuedBookList");
		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}

}