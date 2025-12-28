# OTP Authentication System

A secure authentication system built using **Java Servlets, JDBC, MySQL, and Email OTP verification**.  
This project demonstrates real-world authentication flows and backend best practices.

---

## 🚀 Features
- User Registration
- Email OTP Verification
- Secure Password Hashing (SHA-256)
- Login & Logout
- Session Management
- Forgot Password using OTP
- Clean Success & Error Pages

---

## 🛠️ Tech Stack
- Java 11
- Jakarta Servlet (Tomcat 10)
- MySQL
- JDBC
- HTML, CSS
- Jakarta Mail

---

## 🔐 Authentication Flow
1. User registers with email and password
2. OTP is sent to email
3. User verifies OTP
4. Email is marked as verified
5. Users can log in
6. Forgot password supported via OTP

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the repository

```link
git clone https://github.com/vishal12131213/otp-auth-system.git
```
### 2️⃣ Database Setup

```sql
CREATE DATABASE student_db;
USE student_db;

CREATE TABLE users (
id INT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(100),
email VARCHAR(150) UNIQUE,
password_hash VARCHAR(256),
email_verified BOOLEAN DEFAULT FALSE,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```
### 3️⃣ Configure Database
Create db.properties (not committed to GitHub):
```properties
db.url=jdbc:mysql://localhost:3306/student_db
db.user=your_db_user
db.password=your_db_password
```
### 4️⃣ Configure Email

Create email.properties (not committed to GitHub):
```properties
mail.from=your_email@gmail.com
mail.password=your_app_password
```
### ▶️ Run the Project

- Deploy on Tomcat 10 

- Access the app at: http://localhost:8080/otp-auth-system

### 📌 Future Enhancements

- Servlet Filter for route protection
- Resend OTP with cooldown
- UI improvements
- Use Spring Boot and deploy this

### 👤 Author
Vishal Kumar
B.Tech Graduate | Java Backend Developer