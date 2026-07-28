# Swift ATM Simulator System 🏦

A Java Swing-based ATM and Banking Management System developed using Java, JDBC, MySQL, and NetBeans.

The project simulates common ATM operations such as user registration, login, cash withdrawal, fast cash, deposits, balance enquiry, PIN management, and transaction management.

---

## 📌 Project Overview

Swift ATM Simulator System is a desktop-based banking application designed to demonstrate how an ATM system works using Java GUI components and a MySQL database.

The application provides separate functionalities for customers and administrators.

The system uses:

- Java Swing for the graphical user interface
- JDBC for database connectivity
- MySQL for storing user and transaction data
- Object-Oriented Programming concepts for application structure

---

## ✨ Features

### 👤 Customer Features

- User registration / Signup
- ATM card generation
- PIN creation
- Secure login using card number and PIN
- Cash withdrawal
- Fast Cash
- Cash deposit
- Balance enquiry
- PIN change
- Email update
- Transaction history
- Mini statement
- Logout functionality

### 🔐 Admin Features

- Admin login
- Admin dashboard
- View registered users
- View user information
- Delete users
- Update user information
- View transactions
- Manage banking records

### 💾 Database Features

- MySQL database integration
- JDBC connectivity
- User data storage
- Account information storage
- Transaction records
- Deposit and withdrawal tracking

---

## 🛠️ Tech Stack

| Technology | Usage |
|------------|-------|
| Java | Core application development |
| Java Swing | GUI development |
| JDBC | Database connectivity |
| MySQL | Database management |
| NetBeans | Development IDE |
| Git | Version control |
| GitHub | Source code hosting |

---

## 🏗️ Project Architecture

The application follows a simple layered structure:

```text
User Interface
      ↓
Java Swing Components
      ↓
Event Handling / Business Logic
      ↓
JDBC
      ↓
MySQL Database


#Main Components

BMS.java
   ↓
HomePage.java
   ↓
Login / Signup
   ↓
Transaction.java
   ↓
ATM Operations
   ├── Deposit
   ├── Withdrawal
   ├── FastCash
   ├── BalanceEnquiry
   ├── Pin
   └── MiniStatement


   The administrator has a separate flow:

Admin Login
     ↓
Admin Dashboard
     ├── View Users
     ├── Delete User
     ├── Update User
     └── View Transactions

     The administrator has a separate flow:

Admin Login
     ↓
Admin Dashboard
     ├── View Users
     ├── Delete User
     ├── Update User
     └── View Transactions


     🔌 JDBC Connectivity

The project uses JDBC to connect the Java application with MySQL.

The connection is handled through:

src/ASimulatorSystem/Conn.java

The general connection flow is:

Java Application
      ↓
JDBC Driver
      ↓
MySQL Server
      ↓
bankmanagementsystem