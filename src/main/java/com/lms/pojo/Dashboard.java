package com.lms.pojo;

public class Dashboard {

    private int totalBooks;
    private int totalUsers;
    private int issuedBooks;
    private int availableBooks;
    private int overdueBooks;

    public Dashboard() {

    }

    public Dashboard(int totalBooks, int totalUsers,
                     int issuedBooks,
                     int availableBooks,
                     int overdueBooks) {

        this.totalBooks = totalBooks;
        this.totalUsers = totalUsers;
        this.issuedBooks = issuedBooks;
        this.availableBooks = availableBooks;
        this.overdueBooks = overdueBooks;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    public int getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(int totalUsers) {
        this.totalUsers = totalUsers;
    }

    public int getIssuedBooks() {
        return issuedBooks;
    }

    public void setIssuedBooks(int issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public int getAvailableBooks() {
        return availableBooks;
    }

    public void setAvailableBooks(int availableBooks) {
        this.availableBooks = availableBooks;
    }

    public int getOverdueBooks() {
        return overdueBooks;
    }

    public void setOverdueBooks(int overdueBooks) {
        this.overdueBooks = overdueBooks;
    }

}