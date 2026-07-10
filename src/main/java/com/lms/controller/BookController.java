package com.lms.controller;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lms.pojo.Book;
import com.lms.service.BookService;
import com.lms.userserviceImpl.BookServiceImpl;

@WebServlet("/BookController")
public class BookController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public BookController() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        BookService bookService = new BookServiceImpl();

        // Show Add Book Page
        if ("showAddBook".equalsIgnoreCase(action)) {

            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/addBook.jsp");
            dispatcher.forward(request, response);
        }

        // Add Book
        else if ("addbook".equalsIgnoreCase(action)) {

            String bookTitle = request.getParameter("bookTitle");
            String author = request.getParameter("author");
            String isbn = request.getParameter("isbn");
            String category = request.getParameter("category");
            String publisher = request.getParameter("publisher");
            String availableCopies = request.getParameter("availableCopies");
            String numberOfCopies = request.getParameter("numberOfCopies");

            Book book = new Book();

            book.setTitle(bookTitle);
            book.setAuthor(author);
            book.setCategory(category);
            book.setIsbn(isbn);
            book.setPublisher(publisher);
            book.setTotalCopies(Integer.parseInt(numberOfCopies));
            book.setAvailableCopies(Integer.parseInt(availableCopies));
            book.setCreatedAt(new Date());
            book.setStatus("AVAILABLE");

            if (bookService.isBookExists(isbn)) {

                request.setAttribute("errorMessage",
                        "Book with this ISBN already exists.");

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("jsp/addBook.jsp");

                dispatcher.forward(request, response);
                return;
            }

            boolean flag = bookService.addBook(book);

            if (flag) {

                response.sendRedirect("BookController?action=allBookList");

            } else {

                request.setAttribute("errorMessage",
                        "Something went wrong.");

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("jsp/addBook.jsp");

                dispatcher.forward(request, response);
            }

        }

        // Show All Books
        else if ("allBookList".equalsIgnoreCase(action)) {

            List<Book> bookList = bookService.getAllBookList();

            request.setAttribute("bookList", bookList);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("jsp/bookList.jsp");

            dispatcher.forward(request, response);

        }

        // View Book
        else if ("viewBook".equalsIgnoreCase(action)) {

            long bookId =
                    Long.parseLong(request.getParameter("bookId"));

            Book book =
                    bookService.getBookById(bookId);

            if (book != null) {

                request.setAttribute("book", book);

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("jsp/editBook.jsp");

                dispatcher.forward(request, response);

            } else {

                request.setAttribute("errorMessage",
                        "Book not found.");

                response.sendRedirect("BookController?action=allBookList");
            }

        }

        // Update Book
        else if ("updateBook".equalsIgnoreCase(action)) {

            long bookId =
                    Long.parseLong(request.getParameter("bookId"));

            String bookTitle = request.getParameter("bookTitle");
            String author = request.getParameter("author");
            String isbn = request.getParameter("isbn");
            String category = request.getParameter("category");
            String publisher = request.getParameter("publisher");
            String availableCopies = request.getParameter("availableCopies");
            String numberOfCopies = request.getParameter("numberOfCopies");

            Book book = new Book();

            book.setBookId(bookId);
            book.setTitle(bookTitle);
            book.setAuthor(author);
            book.setCategory(category);
            book.setIsbn(isbn);
            book.setPublisher(publisher);
            book.setAvailableCopies(Integer.parseInt(availableCopies));
            book.setTotalCopies(Integer.parseInt(numberOfCopies));
            book.setStatus("AVAILABLE");

            boolean flag = bookService.updateBook(book);

            if (flag) {

                response.sendRedirect("BookController?action=allBookList");

            } else {

                request.setAttribute("errorMessage",
                        "Book Update Failed.");

                request.setAttribute("book", book);

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("jsp/editBook.jsp");

                dispatcher.forward(request, response);
            }

        }

        // Default
        else {

            List<Book> bookList = bookService.getAllBookList();

            request.setAttribute("bookList", bookList);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("jsp/bookList.jsp");

            dispatcher.forward(request, response);

        }

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

}