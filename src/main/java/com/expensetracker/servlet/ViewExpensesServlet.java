package com.expensetracker.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;

@WebServlet("/viewExpenses")
public class ViewExpensesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ExpenseDAO dao = new ExpenseDAO();
        List<Expense> expenses = dao.getAllExpenses();

        request.setAttribute("expenses", expenses);
        request.getRequestDispatcher("viewExpenses.jsp").forward(request, response);
    }
}
