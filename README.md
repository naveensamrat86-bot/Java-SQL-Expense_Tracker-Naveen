# Java SQL Expense Tracker

A console-based expense management application built with Java, JDBC and MySQL.

## Features
- Create, read, update and delete expense records (CRUD)
- Calculate total spending with SQL `SUM`
- Generate category-wise summaries using `GROUP BY`
- Store amounts accurately with `DECIMAL`
- Use JDBC `PreparedStatement` to parameterize database queries
- Validate console input and handle database errors

## Technology stack
- Java 17
- MySQL 8+
- JDBC and MySQL Connector/J
- Maven

## Project structure
```text
src/main/java/com/naveen/expensetracker/
  DatabaseConnection.java
  Expense.java
  ExpenseDao.java
  ExpenseTrackerApp.java
src/main/resources/db/schema.sql
pom.xml
README.md
.gitignore
```

## Requirements
Install JDK 17+, MySQL Server 8+, and Maven.

## Setup database
Open MySQL Workbench and execute the complete script in:
`src/main/resources/db/schema.sql`

It creates the `expense_tracker` database and `expenses` table.

## Configure database credentials
The app reads these environment variables:
- `DB_URL` (defaults to localhost:3306/expense_tracker)
- `DB_USER` (defaults to root)
- `DB_PASSWORD` (defaults to empty)

Windows PowerShell example for the current terminal:
```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```
Use your own local MySQL credentials. Never commit passwords to GitHub.

## Run
From the project root:
```bash
mvn clean compile
mvn exec:java
```
Maven downloads MySQL Connector/J automatically.

## SQL concepts demonstrated
`CREATE DATABASE`, `CREATE TABLE`, `INSERT`, `SELECT`, `UPDATE`, `DELETE`,
`SUM`, `COALESCE`, `GROUP BY`, `ORDER BY`, primary keys, constraints and indexes.

## Note
This is a console application, not a web application. The repository contains source code and schema only; it does not contain database credentials or personal expense data.

## Author
Naveen Kumar
