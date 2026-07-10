package com.lms.service;

import java.util.List;

import com.lms.pojo.AssignBook;
import com.lms.pojo.Dashboard;

public interface DashboardService {

    Dashboard getDashboardData();

    List<AssignBook> getRecentIssuedBooks();

}