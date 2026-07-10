package com.lms.userserviceImpl;

import java.util.List;

import com.lms.dao.AssignBookDao;
import com.lms.daoImpl.AssignBookDaoImpl;
import com.lms.pojo.AssignBook;
import com.lms.pojo.Book;
import com.lms.pojo.User;
import com.lms.service.AssignBookService;

public class AssignBookServiceImpl implements AssignBookService {

    private AssignBookDao assignBookDao = new AssignBookDaoImpl();

    @Override
    public List<Book> getAvailableBooks() {

        return assignBookDao.getAvailableBooks();

    }

    @Override
    public List<User> getAllUsers() {

        return assignBookDao.getAllUsers();

    }

    @Override
    public boolean assignBook(AssignBook assignBook) {

        return assignBookDao.assignBook(assignBook);

    }

    @Override
    public List<AssignBook> getIssuedBookList() {

        return assignBookDao.getIssuedBookList();

    }

    @Override
    public AssignBook getIssueBookById(int issueId) {

        return assignBookDao.getIssueBookById(issueId);

    }

    @Override
    public boolean returnBook(int issueId) {

        return assignBookDao.returnBook(issueId);

    }

    @Override
    public boolean increaseAvailableCopies(long bookId) {

        return assignBookDao.increaseAvailableCopies(bookId);

    }

}