package com.naveen.expensetracker;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ExpenseTrackerApp {
    private final Scanner in = new Scanner(System.in);
    private final ExpenseDao dao = new ExpenseDao();

    public static void main(String[] args) {
        new ExpenseTrackerApp().run();
    }

    private void run() {
        try (var connection = DatabaseConnection.getConnection()) {
            System.out.println("Connected to MySQL - Java SQL Expense Tracker");
            boolean running = true;
            while (running) {
                System.out.println("\\n1 Add expense  2 View expenses  3 Update expense");
                System.out.println("4 Delete expense  5 Spending summary  6 Exit");
                int choice = readInt("Choose: ");
                try {
                    switch (choice) {
                        case 1 -> addExpense();
                        case 2 -> viewExpenses();
                        case 3 -> updateExpense();
                        case 4 -> deleteExpense();
                        case 5 -> summary();
                        case 6 -> running = false;
                        default -> System.out.println("Choose 1 to 6.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database operation failed: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Cannot connect to MySQL. Check MySQL is running and DB settings are correct.");
            System.out.println("Details: " + e.getMessage());
        } finally {
            in.close();
        }
    }

    private void addExpense() throws SQLException {
        BigDecimal amount = readAmount();
        String category = readRequired("Category: ");
        LocalDate date = readDate();
        System.out.print("Description (optional): ");
        dao.add(amount, category, date, in.nextLine().trim());
        System.out.println("Expense added.");
    }

    private void viewExpenses() throws SQLException {
        var expenses = dao.findAll();
        if (expenses.isEmpty()) { System.out.println("No expenses found."); return; }
        System.out.printf("%-5s %-12s %-16s %-12s %s%n", "ID", "DATE", "CATEGORY", "AMOUNT", "DESCRIPTION");
        for (Expense e : expenses) {
            System.out.printf("%-5d %-12s %-16s %-12s %s%n", e.getId(), e.getDate(),
                e.getCategory(), e.getAmount(), e.getDescription() == null ? "" : e.getDescription());
        }
    }

    private void updateExpense() throws SQLException {
        long id = readLong("Expense ID: ");
        BigDecimal amount = readAmount();
        String category = readRequired("New category: ");
        LocalDate date = readDate();
        System.out.print("New description: ");
        boolean ok = dao.update(id, amount, category, date, in.nextLine().trim());
        System.out.println(ok ? "Updated." : "Expense ID not found.");
    }

    private void deleteExpense() throws SQLException {
        boolean ok = dao.delete(readLong("Expense ID to delete: "));
        System.out.println(ok ? "Deleted." : "Expense ID not found.");
    }

    private void summary() throws SQLException {
        System.out.println("Total spending: " + dao.total());
        dao.categorySummary();
    }

    private BigDecimal readAmount() {
        while (true) {
            System.out.print("Amount: ");
            try {
                BigDecimal value = new BigDecimal(in.nextLine().trim());
                if (value.compareTo(BigDecimal.ZERO) > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter an amount greater than zero.");
        }
    }

    private String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private LocalDate readDate() {
        while (true) {
            System.out.print("Date (YYYY-MM-DD): ");
            try { return LocalDate.parse(in.nextLine().trim()); }
            catch (DateTimeParseException e) { System.out.println("Use YYYY-MM-DD format."); }
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a whole number."); }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Long.parseLong(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid ID."); }
        }
    }
}
