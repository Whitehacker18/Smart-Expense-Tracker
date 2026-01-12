<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Smart Expense Tracker</title>
</head>
<body>

<h2>Smart Expense Tracker</h2>

<%
    String status = request.getParameter("status");
    if ("success".equals(status)) {
%>
    <p style="color: green;">Expense added successfully ✅</p>
<%
    } else if ("error".equals(status)) {
%>
    <p style="color: red;">Failed to add expense ❌</p>
<%
    }
%>

<form action="addExpense" method="post">
    <label>Title:</label><br>
    <input type="text" name="title" required><br><br>

    <label>Category:</label><br>
    <input type="text" name="category" required><br><br>

    <label>Amount:</label><br>
    <input type="number" step="0.01" name="amount" required><br><br>

    <label>Date:</label><br>
    <input type="date" name="expenseDate" required><br><br>

    <button type="submit">Add Expense</button>
</form>

</body>
</html>
