<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.expensetracker.model.Expense" %>

<%
    Expense expense = (Expense) request.getAttribute("expense");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Expense</title>
</head>
<body>

<h2>Edit Expense</h2>

<form action="editExpense" method="post">

    <input type="hidden" name="id" value="<%= expense.getId() %>">

    <label>Title:</label><br>
    <input type="text" name="title" value="<%= expense.getTitle() %>" required><br><br>

    <label>Category:</label><br>
    <input type="text" name="category" value="<%= expense.getCategory() %>" required><br><br>

    <label>Amount:</label><br>
    <input type="number" step="0.01" name="amount" value="<%= expense.getAmount() %>" required><br><br>

    <label>Date:</label><br>
    <input type="date" name="expenseDate"
           value="<%= expense.getExpenseDate() != null ? expense.getExpenseDate() : "" %>"><br><br>

    <button type="submit">Update Expense</button>

</form>

<br>
<a href="viewExpenses">← Back to Expenses</a>

</body>
</html>
