package com.lms.service;

import java.util.List;

import com.lms.pojo.AssignBook;
import com.lms.pojo.Book;
import com.lms.pojo.User;

public interface AssignBookService {

    // Get all available books
    List<Book> getAvailableBooks();

    // Get all users
    List<User> getAllUsers();

    // Assign a book
    boolean assignBook(AssignBook assignBook);

    // View all issued books
    List<AssignBook> getIssuedBookList();

    // Get issue details by issue ID
    AssignBook getIssueBookById(int issueId);

    // Return issued book
    boolean returnBook(int issueId);

    // Increase available copies after returning a book
    boolean increaseAvailableCopies(long bookId);

}