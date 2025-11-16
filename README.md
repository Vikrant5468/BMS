# Banking Management System

A simple **Banking Management System** built using **Java, JDBC, and MySQL**.  
This project allows users to create accounts, deposit/withdraw money, check balances, and view transaction history.  
It demonstrates core concepts of Java programming and database connectivity.

---

## 🚀 Features

- Create a new bank account  
- Deposit money  
- Withdraw money  
- Check account balance  
- View transaction history  
- Fully connected to MySQL using JDBC  
- Clean and modular code structure  

---

## 🛠️ Technologies Used

- **Java (Core Java)**
- **JDBC**
- **Oracle Database (XE/Standard)**
- **SQL**

---

## 📂 Project Structure

Banking_Management_System/

│

├── BMS.java # Main application file with Oracle JDBC connection

├── banking_tables.sql # SQL script for creating tables

└── README.md # Project documentation

## 🗄️ Database Setup

---

## 🗄️ Database Setup (Oracle)

1. Install **Oracle Database (XE recommended)**  
2. Open **SQL*Plus** or Oracle SQL Developer  
3. Create required tables:

```sql
-- Customers Table
CREATE TABLE Customers (
    customer_id NUMBER PRIMARY KEY,
    name VARCHAR2(50),
    email VARCHAR2(50),
    phone VARCHAR2(15)
);

-- Accounts Table
CREATE TABLE Accounts (
    account_id NUMBER PRIMARY KEY,
    customer_id NUMBER,
    balance NUMBER,
    FOREIGN KEY (customer_id) REFERENCES Customers(customer_id)
);
```
Or simply import the included banking_tables.sql.

---

## ▶️ How to Run ##

1. Install JDK (17+ recommended)
2. Install Oracle Database XE
3. Download the Oracle JDBC Driver (ojdbc8.jar)
4. Add the .jar file to your classpath
5. Compile and run:
```bash
  javac BMS.java
  java BMS
