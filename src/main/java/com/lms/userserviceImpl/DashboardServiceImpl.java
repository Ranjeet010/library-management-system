package com.lms.userserviceImpl;

import java.util.List;

import com.lms.dao.DashboardDao;
import com.lms.daoImpl.DashboardDaoImpl;
import com.lms.pojo.AssignBook;
import com.lms.pojo.Dashboard;
import com.lms.service.DashboardService;

public class DashboardServiceImpl implements DashboardService {

    private DashboardDao dashboardDao = new DashboardDaoImpl();

    @Override
    public Dashboard getDashboardData() {

        return dashboardDao.getDashboardData();

    }

    @Override
    public List<AssignBook> getRecentIssuedBooks() {

        return dashboardDao.getRecentIssuedBooks();

    }

}