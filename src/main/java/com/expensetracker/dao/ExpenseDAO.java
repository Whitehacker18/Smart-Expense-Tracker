package com.expensetracker.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.expensetracker.model.Expense;
import com.expensetracker.util.DBConnection;

public class ExpenseDAO {

    // =========================
    // ADD EXPENSE
    // =========================
    public boolean addExpense(Expense expense) {

        String sql = "INSERT INTO expenses (title, category, amount, expense_date) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, expense.getTitle());
            ps.setString(2, expense.getCategory());
            ps.setDouble(3, expense.getAmount());

            if (expense.getExpenseDate() != null) {
                ps.setDate(4, expense.getExpenseDate());
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ ERROR IN DAO INSERT");
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // VIEW ALL EXPENSES
    // =========================
    public List<Expense> getAllExpenses() {

        List<Expense> expenses = new ArrayList<>();

        String sql = "SELECT id, title, category, amount, expense_date FROM expenses ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Expense expense = new Expense(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getDate("expense_date")
                );
                expenses.add(expense);
            }

        } catch (Exception e) {
            System.out.println("❌ ERROR FETCHING EXPENSES");
            e.printStackTrace();
        }

        return expenses;
    }

    // =========================
    // DELETE EXPENSE
    // =========================
    public boolean deleteExpense(int id) {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ ERROR IN DAO DELETE");
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // GET EXPENSE BY ID (EDIT - LOAD FORM)
    // =========================
    public Expense getExpenseById(int id) {

        Expense expense = null;
        String sql = "SELECT id, title, category, amount, expense_date FROM expenses WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                expense = new Expense(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getDate("expense_date")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ ERROR FETCHING EXPENSE BY ID");
            e.printStackTrace();
        }

        return expense;
    }

    // =========================
    // UPDATE EXPENSE (EDIT - SAVE)
    // =========================
    public boolean updateExpense(Expense expense) {

        String sql = "UPDATE expenses SET title=?, category=?, amount=?, expense_date=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, expense.getTitle());
            ps.setString(2, expense.getCategory());
            ps.setDouble(3, expense.getAmount());

            if (expense.getExpenseDate() != null) {
                ps.setDate(4, expense.getExpenseDate());
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }

            ps.setInt(5, expense.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ ERROR UPDATING EXPENSE");
            e.printStackTrace();
            return false;
        }
    }
}
