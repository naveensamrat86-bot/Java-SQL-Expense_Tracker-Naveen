package com.naveen.expensetracker;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDao {
    public void add(BigDecimal amount, String category, LocalDate date, String description) throws SQLException {
        String sql = "INSERT INTO expenses(amount, category, expense_date, description) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setBigDecimal(1, amount);
            p.setString(2, category);
            p.setDate(3, Date.valueOf(date));
            p.setString(4, description);
            p.executeUpdate();
        }
    }

    public List<Expense> findAll() throws SQLException {
        List<Expense> result = new ArrayList<>();
        String sql = "SELECT id, amount, category, expense_date, description FROM expenses ORDER BY expense_date DESC, id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                result.add(new Expense(r.getLong("id"), r.getBigDecimal("amount"),
                    r.getString("category"), r.getDate("expense_date").toLocalDate(),
                    r.getString("description")));
            }
        }
        return result;
    }

    public boolean update(long id, BigDecimal amount, String category, LocalDate date, String description) throws SQLException {
        String sql = "UPDATE expenses SET amount=?, category=?, expense_date=?, description=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setBigDecimal(1, amount);
            p.setString(2, category);
            p.setDate(3, Date.valueOf(date));
            p.setString(4, description);
            p.setLong(5, id);
            return p.executeUpdate() > 0;
        }
    }

    public boolean delete(long id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM expenses WHERE id=?")) {
            p.setLong(1, id);
            return p.executeUpdate() > 0;
        }
    }

    public BigDecimal total() throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT COALESCE(SUM(amount), 0) AS total FROM expenses");
             ResultSet r = p.executeQuery()) {
            r.next();
            return r.getBigDecimal("total");
        }
    }

    public void categorySummary() throws SQLException {
        String sql = "SELECT category, SUM(amount) AS total, COUNT(*) AS records FROM expenses GROUP BY category ORDER BY total DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {
            System.out.println("\\nCategory-wise summary");
            while (r.next()) {
                System.out.printf("%-18s %10s (%d records)%n",
                    r.getString("category"), r.getBigDecimal("total"), r.getInt("records"));
            }
        }
    }
}
