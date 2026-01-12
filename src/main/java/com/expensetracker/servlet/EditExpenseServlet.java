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

@WebServlet("/editExpense")
public class EditExpenseServlet extends HttpServlet {

    // =========================
    // LOAD EXPENSE (SHOW EDIT FORM)
    // =========================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        ExpenseDAO dao = new ExpenseDAO();
        Expense expense = dao.getExpenseById(id);

        request.setAttribute("expense", expense);
        request.getRequestDispatcher("editExpense.jsp").forward(request, response);
    }

    // =========================
    // UPDATE EXPENSE (FORM SUBMIT)
    // =========================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String category = request.getParameter("category");
        double amount = Double.parseDouble(request.getParameter("amount"));
        String dateStr = request.getParameter("expenseDate");

        Date expenseDate = null;
        if (dateStr != null && !dateStr.isEmpty()) {
            expenseDate = Date.valueOf(dateStr);
        }

        Expense expense = new Expense(id, title, category, amount, expenseDate);

        ExpenseDAO dao = new ExpenseDAO();
        boolean success = dao.updateExpense(expense);

        if (success) {
            response.sendRedirect("viewExpenses");
        } else {
            response.sendRedirect("editExpense?id=" + id + "&status=error");
        }
    }
}
