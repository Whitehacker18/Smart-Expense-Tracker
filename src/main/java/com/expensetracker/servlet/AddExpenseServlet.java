package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;

@WebServlet("/addExpense")
public class AddExpenseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String category = request.getParameter("category");
        double amount = Double.parseDouble(request.getParameter("amount"));
        String dateStr = request.getParameter("expenseDate");

        System.out.println("TITLE: " + title);
        System.out.println("CATEGORY: " + category);
        System.out.println("AMOUNT: " + amount);
        System.out.println("DATE STRING: " + dateStr);

        Date expenseDate = null;
        if (dateStr != null && !dateStr.isEmpty()) {
            expenseDate = Date.valueOf(dateStr);
        }

        Expense expense = new Expense(title, category, amount, expenseDate);
        ExpenseDAO dao = new ExpenseDAO();

        boolean success = dao.addExpense(expense);

        if (success) {
            response.sendRedirect("index.jsp?status=success");
        } else {
            response.sendRedirect("index.jsp?status=error");
        }
    }
}


