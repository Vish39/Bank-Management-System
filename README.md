# 🏦 Bank Management System

A console-based Bank Management System developed using **Java, Hibernate ORM, and MySQL**. This project provides a structured banking application with user and admin management, account operations, fund transfers, and transaction management.

## 🚀 Technologies Used

- **Java** – Core programming language
- **Hibernate ORM 5.4.18** – Object Relational Mapping
- **MySQL** – Database management system
- **JDBC** – Database connectivity
- **Maven / Java Libraries** – Dependency management (if applicable)
- **JavaMail / Resend API** – Email notifications (if configured)

## ✨ Features

### 👤 User Management
- User Registration
- User Login
- Change Password
- User Account Management

### 🔐 Admin Management
- Admin Registration
- Admin Login
- Admin Registration protected by an invitation code
- Admin-specific access and validation

### 💳 Banking Operations
- Bank Account Management
- Account Creation
- Balance Management
- Money Transfer between accounts
- Transaction Management

### 📧 Email Notifications
- Account creation confirmation emails
- Transaction notification emails
- Notifications sent to the registered account holder (when email integration is configured)

### 🗄️ Database Management
- Hibernate ORM integration
- Entity-based database mapping
- MySQL database connectivity
- Transaction management
- Data persistence using Hibernate

## 📂 Project Structure

```text
BankManagementSystem/
│
├── src/
│   ├── com.controller/
│   ├── com.dao/
│   ├── com.entity/
│   ├── com.enums/
│   ├── com.service/
│   ├── com.test/
│   └── com.util/
│
├── lib/
│
├── .classpath
├── .project
├── .gitignore
└── README.md
```

*Note: Package names and folders may vary according to the final project structure.*

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/Bank-Management-System.git
```

### 2. Open the Project

- Open Eclipse IDE.
- Import the project into your workspace.
- Configure the required Java libraries.

### 3. Configure MySQL

Create a database:

```sql
CREATE DATABASE bank_management_system;
```

Configure your MySQL connection details in the project.

### 4. Configure Hibernate

The project uses programmatic Hibernate configuration without requiring an XML configuration file.

Update the database connection properties according to your MySQL setup.

### 5. Run the Application

Run the main class containing the application entry point.

## 🔒 Security Considerations

- Admin registration is protected using an invitation code.
- Database credentials should be stored securely.
- Email API keys should be configured through environment variables.
- Never commit passwords, API keys, or other sensitive information to GitHub.

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java Object-Oriented Programming.
- Hibernate ORM and entity mapping.
- MySQL database integration.
- CRUD operations.
- Exception handling.
- Database transaction management.
- Role-based access control.
- Email API integration.
- Git and GitHub version control.

## 👨‍💻 Developer

**Vishwajeet Mapari**

Java Developer | Hibernate | MySQL

---

⭐ If you find this project interesting, feel free to explore the repository!
