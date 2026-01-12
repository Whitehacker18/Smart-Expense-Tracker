<%@ page import="java.util.*, com.expensetracker.model.Expense" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Expenses</title>
</head>
<body>

<h2>All Expenses</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Category</th>
        <th>Amount</th>
        <th>Date</th>
    </tr>

    <%
        List<Expense> expenses = (List<Expense>) request.getAttribute("expenses");
        if (expenses != null && !expenses.isEmpty()) {
            for (Expense e : expenses) {
    %>
    <tr>
    <td><%= e.getId() %></td>
    <td><%= e.getTitle() %></td>
    <td><%= e.getCategory() %></td>
    <td><%= e.getAmount() %></td>
    <td><%= e.getExpenseDate() %></td>
    <td>
        <a href="editExpense?id=<%= e.getId() %>">Edit</a>
        <a href="deleteExpense?id=<%= e.getId() %>"
           onclick="return confirm('Are you sure you want to delete this expense?');">
           Delete
        </a>
    </td>
</tr>
    
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="5">No expenses found</td>
    </tr>
    <% } %>
</table>

<br>
<%@ page contentType="text/html; charset=UTF-8" %>
<a href="index.jsp">⬅ Back to Add Expense</a>

</body>
</html>
