package com.lms.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lms.dao.DashboardDao;
import com.lms.pojo.AssignBook;
import com.lms.pojo.Dashboard;
import com.lms.util.DbUtil;

public class DashboardDaoImpl implements DashboardDao {

    @Override
    public Dashboard getDashboardData() {

        Dashboard dashboard = new Dashboard();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            conn = DbUtil.getConnection();

            // Total Books
            String totalBooksSql = "SELECT COUNT(*) FROM books";
            ps = conn.prepareStatement(totalBooksSql);
            rs = ps.executeQuery();

            if (rs.next()) {
                dashboard.setTotalBooks(rs.getInt(1));
            }

            rs.close();
            ps.close();

            // Total Users
            String totalUsersSql = "SELECT COUNT(*) FROM users WHERE role='USER'";
            ps = conn.prepareStatement(totalUsersSql);
            rs = ps.executeQuery();

            if (rs.next()) {
                dashboard.setTotalUsers(rs.getInt(1));
            }

            rs.close();
            ps.close();

            // Issued Books
            String issuedBooksSql = "SELECT COUNT(*) FROM book_issued WHERE status='ISSUED'";
            ps = conn.prepareStatement(issuedBooksSql);
            rs = ps.executeQuery();

            if (rs.next()) {
                dashboard.setIssuedBooks(rs.getInt(1));
            }

            rs.close();
            ps.close();

            // Available Books
            String availableBooksSql = "SELECT SUM(available_copies) FROM books";
            ps = conn.prepareStatement(availableBooksSql);
            rs = ps.executeQuery();

            if (rs.next()) {
                dashboard.setAvailableBooks(rs.getInt(1));
            }

            rs.close();
            ps.close();

            // Overdue Books
            String overdueBooksSql =
                    "SELECT COUNT(*) FROM book_issued "
                  + "WHERE due_date < CURDATE() "
                  + "AND status='ISSUED'";

            ps = conn.prepareStatement(overdueBooksSql);
            rs = ps.executeQuery();

            if (rs.next()) {
                dashboard.setOverdueBooks(rs.getInt(1));
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (ps != null)
                    ps.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }

        }

        return dashboard;
    }

    @Override
    public List<AssignBook> getRecentIssuedBooks() {

        List<AssignBook> issuedBookList = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            conn = DbUtil.getConnection();

            String sql =
                    "SELECT bi.issue_id, "
                  + "b.book_id, "
                  + "b.title, "
                  + "b.author, "
                  + "b.category, "
                  + "b.isbn, "
                  + "u.user_id, "
                  + "CONCAT(u.first_name,' ',u.last_name) AS user_name, "
                  + "u.email, "
                  + "bi.issue_date, "
                  + "bi.due_date, "
                  + "bi.return_date, "
                  + "bi.status, "
                  + "bi.remarks "
                  + "FROM book_issued bi "
                  + "INNER JOIN books b ON bi.book_id = b.book_id "
                  + "INNER JOIN users u ON bi.user_id = u.user_id "
                  + "ORDER BY bi.issue_id DESC "
                  + "LIMIT 10";

            ps = conn.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                AssignBook issue = new AssignBook();

                issue.setIssueId(rs.getInt("issue_id"));
                issue.setBookId(rs.getLong("book_id"));
                issue.setBookTitle(rs.getString("title"));
                issue.setAuthor(rs.getString("author"));
                issue.setCategory(rs.getString("category"));
                issue.setIsbn(rs.getString("isbn"));
                issue.setUserId(rs.getLong("user_id"));
                issue.setUserName(rs.getString("user_name"));
                issue.setUserEmail(rs.getString("email"));
                issue.setIssueDate(rs.getDate("issue_date"));
                issue.setDueDate(rs.getDate("due_date"));
                issue.setReturnDate(rs.getDate("return_date"));
                issue.setStatus(rs.getString("status"));
                issue.setRemarks(rs.getString("remarks"));

                issuedBookList.add(issue);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (ps != null)
                    ps.close();

                if (conn != null)
                    conn.close();

            } catch (SQLException e) {

                e.printStackTrace();

            }

        }

        return issuedBookList;
    }

}