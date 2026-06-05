# Banking System with JDBC

A console-based Banking Management System developed using Java, JDBC, MySQL, and Maven. This project demonstrates database connectivity, account management, transaction processing, and JDBC transaction handling.

## Features

* Create Bank Account
* View All Accounts
* Deposit Money
* Withdraw Money
* Check Account Balance
* Transfer Money Between Accounts
* View Transaction History
* JDBC PreparedStatement Usage
* MySQL Database Integration
* Transaction Management using Commit and Rollback

## Technologies Used

* Java
* JDBC
* MySQL
* Maven
* IntelliJ IDEA

## Project Structure

```text
Bankingsystem
│
├── src
│   └── main
│       └── java
│           └── com.bankingsystem
│               ├── Account.java
│               ├── DBConnection.java
│               ├── AccountDAO.java
│               ├── TransactionDAO.java
│               └── Main.java
│
├── pom.xml
└── README.md
```

## Database Setup

### Create Database

```sql
CREATE DATABASE banking_system;
USE banking_system;
```

### Create Accounts Table

```sql
CREATE TABLE accounts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL,
    type VARCHAR(50) NOT NULL
);
```

### Create Transactions Table

```sql
CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    from_acc INT,
    to_acc INT,
    amount DOUBLE NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Maven Dependency

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.4.0</version>
</dependency>
```

## How to Run

1. Install MySQL Server.
2. Create the database and tables.
3. Configure database credentials in `DBConnection.java`.
4. Open the project in IntelliJ IDEA.
5. Run `Main.java`.
6. Use the menu options to perform banking operations.

## Sample Operations

### Create Account

```text
1
Arun
10000
Savings
```

### Deposit Money

```text
3
1
2000
```

### Withdraw Money

```text
4
1
1000
```

### Transfer Money

```text
6
1
2
3000
```

### View Transaction History

```text
7
```

## Learning Outcomes

* Object-Oriented Programming
* JDBC Connectivity
* PreparedStatement Usage
* SQL Database Design
* Transaction Management
* Exception Handling
* Maven Dependency Management

## Future Enhancements

* User Authentication
* Interest Calculation
* Account Update/Delete
* GUI using JavaFX or Swing
* REST API using Spring Boot
* Online Banking Features

## Author

M. Thanneermalai

B.Tech Computer Science and Engineering

Java | JDBC | MySQL | Software Development
