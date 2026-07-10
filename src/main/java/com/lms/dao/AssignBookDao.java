package com.lms.dao;

import java.util.List;

import com.lms.pojo.AssignBook;
import com.lms.pojo.Book;
import com.lms.pojo.User;

public interface AssignBookDao {

    // Get all available books
    List<Book> getAvailableBooks();

    // Get all users
    List<User> getAllUsers();

    // Assign book to user
    boolean assignBook(AssignBook assignBook);

    // Get all issued books
    List<AssignBook> getIssuedBookList();

    // Get issue details by issueId
    AssignBook getIssueBookById(int issueId);

    // Return issued book
    boolean returnBook(int issueId);

    // Increase available copies after return
    boolean increaseAvailableCopies(long bookId);

}