package com.lms.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lms.dao.AssignBookDao;
import com.lms.pojo.AssignBook;
import com.lms.pojo.Book;
import com.lms.pojo.User;
import com.lms.util.DbUtil;

public class AssignBookDaoImpl implements AssignBookDao {

    @Override
    public List<Book> getAvailableBooks() {

        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        List<Book> bookList = new ArrayList<>();

        try {

            String sql =
                    "SELECT * FROM books " +
                    "WHERE available_copies > 0 " +
                    "ORDER BY title";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            rs = preparedStatement.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setBookId(rs.getLong("book_id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setCategory(rs.getString("category"));
                book.setIsbn(rs.getString("isbn"));
                book.setPublisher(rs.getString("publisher"));
                book.setTotalCopies(rs.getInt("total_copies"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                book.setStatus(rs.getString("status"));

                bookList.add(book);

            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (preparedStatement != null)
                    preparedStatement.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }

        }

        return bookList;
    }

    @Override
    public List<User> getAllUsers() {

        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        List<User> userList = new ArrayList<>();

        try {

            String sql =
                    "SELECT * FROM users " +
                    "WHERE role='USER' " +
                    "ORDER BY first_name";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            rs = preparedStatement.executeQuery();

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

                if (preparedStatement != null)
                    preparedStatement.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }

        }

        return userList;
    }

    @Override
    public boolean assignBook(AssignBook assignBook) {

        Connection conn = null;
        PreparedStatement preparedStatement = null;

        try {

            conn = DbUtil.getConnection();

            conn.setAutoCommit(false);

            String sql =
                    "INSERT INTO book_issued(book_id,user_id,issue_date,due_date,status,remarks) "
                            + "VALUES(?,?,?,?,?,?)";

            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setLong(1, assignBook.getBookId());
            preparedStatement.setLong(2, assignBook.getUserId());
            preparedStatement.setDate(3, assignBook.getIssueDate());
            preparedStatement.setDate(4, assignBook.getDueDate());
            preparedStatement.setString(5, assignBook.getStatus());
            preparedStatement.setString(6, assignBook.getRemarks());

            int issueRow = preparedStatement.executeUpdate();

            preparedStatement.close();

            String updateBookSql =
                    "UPDATE books "
                            + "SET available_copies = available_copies - 1 "
                            + "WHERE book_id=? AND available_copies > 0";

            preparedStatement = conn.prepareStatement(updateBookSql);

            preparedStatement.setLong(1, assignBook.getBookId());

            int updateRow = preparedStatement.executeUpdate();

            if (issueRow > 0 && updateRow > 0) {

                conn.commit();

                return true;

            } else {

                conn.rollback();

            }

        } catch (Exception e) {

            try {

                if (conn != null) {

                    conn.rollback();

                }

            } catch (SQLException ex) {

                ex.printStackTrace();

            }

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
    public List<AssignBook> getIssuedBookList() {

        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        List<AssignBook> issuedBookList = new ArrayList<>();

        try {

            String sql =
                    "SELECT bi.issue_id, "
                  + "bi.book_id, "
                  + "bi.user_id, "
                  + "bi.issue_date, "
                  + "bi.due_date, "
                  + "bi.return_date, "
                  + "bi.status, "
                  + "bi.remarks, "
                  + "b.title, "
                  + "b.author, "
                  + "b.category, "
                  + "b.isbn, "
                  + "CONCAT(u.first_name,' ',u.last_name) AS user_name, "
                  + "u.email, "
                  + "u.phone_no "
                  + "FROM book_issued bi "
                  + "INNER JOIN books b ON bi.book_id = b.book_id "
                  + "INNER JOIN users u ON bi.user_id = u.user_id "
                  + "WHERE bi.status='ISSUED' "
                  + "ORDER BY bi.issue_id DESC";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            rs = preparedStatement.executeQuery();

            while (rs.next()) {

                AssignBook assignBook = new AssignBook();

                assignBook.setIssueId(rs.getInt("issue_id"));
                assignBook.setBookId(rs.getLong("book_id"));
                assignBook.setUserId(rs.getLong("user_id"));

                assignBook.setBookTitle(rs.getString("title"));
                assignBook.setAuthor(rs.getString("author"));
                assignBook.setCategory(rs.getString("category"));
                assignBook.setIsbn(rs.getString("isbn"));

                assignBook.setUserName(rs.getString("user_name"));
                assignBook.setUserEmail(rs.getString("email"));
                assignBook.setPhoneNo(rs.getString("phone_no"));

                assignBook.setIssueDate(rs.getDate("issue_date"));
                assignBook.setDueDate(rs.getDate("due_date"));
                assignBook.setReturnDate(rs.getDate("return_date"));

                assignBook.setStatus(rs.getString("status"));
                assignBook.setRemarks(rs.getString("remarks"));

                issuedBookList.add(assignBook);
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (preparedStatement != null)
                    preparedStatement.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }
        }

        
        
        System.out.println("DAO Issued Book List Size = " + issuedBookList.size());

        for (AssignBook book : issuedBookList) {
            System.out.println(book.getIssueId() + " - " + book.getBookTitle());
        }
        
        
        
        
        
        return issuedBookList;
    }

    @Override
    public AssignBook getIssueBookById(int issueId) {

        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {

            String sql =
                    "SELECT bi.issue_id, "
                  + "bi.book_id, "
                  + "bi.user_id, "
                  + "bi.issue_date, "
                  + "bi.due_date, "
                  + "bi.return_date, "
                  + "bi.status, "
                  + "bi.remarks, "
                  + "b.title, "
                  + "b.author, "
                  + "b.category, "
                  + "b.isbn, "
                  + "CONCAT(u.first_name,' ',u.last_name) AS user_name, "
                  + "u.email, "
                  + "u.phone_no "
                  + "FROM book_issued bi "
                  + "INNER JOIN books b ON bi.book_id = b.book_id "
                  + "INNER JOIN users u ON bi.user_id = u.user_id "
                  + "WHERE bi.issue_id=?";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setInt(1, issueId);

            rs = preparedStatement.executeQuery();

            if (rs.next()) {

                AssignBook assignBook = new AssignBook();

                assignBook.setIssueId(rs.getInt("issue_id"));
                assignBook.setBookId(rs.getLong("book_id"));
                assignBook.setUserId(rs.getLong("user_id"));

                assignBook.setBookTitle(rs.getString("title"));
                assignBook.setAuthor(rs.getString("author"));
                assignBook.setCategory(rs.getString("category"));
                assignBook.setIsbn(rs.getString("isbn"));

                assignBook.setUserName(rs.getString("user_name"));
                assignBook.setUserEmail(rs.getString("email"));
                assignBook.setPhoneNo(rs.getString("phone_no"));

                assignBook.setIssueDate(rs.getDate("issue_date"));
                assignBook.setDueDate(rs.getDate("due_date"));
                assignBook.setReturnDate(rs.getDate("return_date"));

                assignBook.setStatus(rs.getString("status"));
                assignBook.setRemarks(rs.getString("remarks"));

                return assignBook;
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (preparedStatement != null)
                    preparedStatement.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }
        }

        return null;
    }

    @Override
    public boolean returnBook(int issueId) {

        Connection conn = null;
        PreparedStatement preparedStatement = null;

        try {

            String sql =
                    "UPDATE book_issued "
                  + "SET status='RETURNED', "
                  + "return_date=CURDATE() "
                  + "WHERE issue_id=?";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setInt(1, issueId);

            return preparedStatement.executeUpdate() > 0;

        } catch (Exception e) {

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
    public boolean increaseAvailableCopies(long bookId) {

        Connection conn = null;
        PreparedStatement preparedStatement = null;

        try {

            String sql =
                    "UPDATE books "
                  + "SET available_copies = available_copies + 1 "
                  + "WHERE book_id=?";

            conn = DbUtil.getConnection();

            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setLong(1, bookId);

            return preparedStatement.executeUpdate() > 0;

        } catch (Exception e) {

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

}

