package com.lms.userserviceImpl;

import java.util.List;

import com.lms.dao.BookDao;
import com.lms.daoImpl.BookDaoImpl;
import com.lms.pojo.Book;
import com.lms.service.BookService;

public class BookServiceImpl implements BookService{
	
	BookDao bookDao = new BookDaoImpl();
	

	@Override
	public boolean addBook(Book book) {
		
		return bookDao.addBook(book);
	}

	@Override
	public boolean updateBook(Book book) {
		// TODO Auto-generated method stub
		return bookDao.updateBook(book);
	}

	@Override
	public List<Book> getAllBookList() {
		
		return bookDao.getAllBookList();
	}

	@Override
	public List<Book> getAllBookByStatus(String status) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public boolean isBookExists(String isbn) {

	    return bookDao.isBookExists(isbn);

	}

	@Override
	public Book getBookById(long bookId) {
		// TODO Auto-generated method stub
		return bookDao.getBookById(bookId);
	}
	

}
