# 📚 Library Management System

<p align="center">

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Jakarta Servlet](https://img.shields.io/badge/Jakarta_Servlet-6.1-005C8A?style=for-the-badge&logo=eclipse&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-9.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.2-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-11-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)

</p>

<p align="center">
A full-stack enterprise web application built using <b>Java, Jakarta Servlet, JSP, Servlets, JDBC, MySQL and Bootstrap</b> to automate library operations including book management, member registration and transaction tracking.
</p>

---

## 📖 About

This project demonstrates my understanding of Java web application development using MVC architecture, Servlets, JSP, JDBC and MySQL. It provides a complete solution for managing books, users and book transactions through a responsive and user-friendly interface.

---

## 🌐 Live Demo

**Live App:** [Open Library Management System](https://library-management-system-production-2c964e8e.up.railway.app)

> **Note:** Hosted on Railway's serverless free tier—if the container has been idle, the initial page load may take ~10–20 seconds while it wakes up.

### 🔑 Demo Credentials

Use the pre-seeded administrator account to explore the dashboard, manage books/members, and test issue/return workflows:

| Role | Email / Username | Password |
| :--- | :--- | :--- |
| **Admin** | `admin@library.com` | `admin123` |

*(Shared demo database—feel free to add, edit, or issue sample records to test live MySQL persistence.)*

---

## 🎥 Demo

<p align="center">
<a href="https://github.com/user-attachments/assets/f80c612f-2d38-4a91-8b5d-360714f8ff6f">
<img src="libraryapp/src/main/webapp/assets/dashboard.png" width="900">
</a>
</p>

<p align="center">
<b>▶️ Click the image above to watch the demo video</b>
</p>

---

## 🚀 Features

### 📊 Dashboard

- View total books
- Monitor registered users
- Track issued books
- View returned books
- Interactive statistics cards

### 📚 Book Management

- Add new books
- View available inventory
- Maintain complete catalog
- Store author and publication details

### 👤 Member Management

- Register new members
- Client-side form validation
- Store complete member information
- Prevent invalid submissions

### 🔄 Book Transactions

- Issue books
- Return books
- Automatic due date calculation
- Transaction tracking

### 📅 Status Tracking

- Active
- Due Today
- Overdue

### 🔒 Security & Reliability

- Authentication Filters
- JDBC Prepared Statements
- Null-safe Validation
- Transaction Handling
- MVC Architecture
- DAO Pattern

---

## 🛠 Tech Stack

| Category | Technologies |
|----------|--------------|
| Language | Java 17 |
| Backend | Jakarta Servlet 6.1, JSP, JSTL |
| Frontend | HTML5, CSS3, JavaScript (ES6), Bootstrap 5.3.2 |
| Database | MySQL, JDBC (MySQL Connector/J 9.0.0) |
| Architecture | MVC + DAO |
| Build Tool | Maven |
| Server | Apache Tomcat 11 |

---

## 📸 Screenshots

<table>

<tr>
<td align="center"><b>Login</b></td>
<td align="center"><b>Dashboard</b></td>
</tr>

<tr>
<td>
<img src="libraryapp/src/main/webapp/assets/login.png" width="450">
</td>

<td>
<img src="libraryapp/src/main/webapp/assets/dashboard.png" width="450">
</td>
</tr>

<tr>
<td align="center"><b>Books</b></td>
<td align="center"><b>Users</b></td>
</tr>

<tr>
<td>
<img src="libraryapp/src/main/webapp/assets/books.png" width="450">
</td>

<td>
<img src="libraryapp/src/main/webapp/assets/users.png" width="450">
</td>
</tr>

<tr>
<td align="center"><b>Add Book</b></td>
<td align="center"><b>Add User</b></td>
</tr>

<tr>
<td>
<img src="libraryapp/src/main/webapp/assets/addBook.png" width="450">
</td>

<td>
<img src="libraryapp/src/main/webapp/assets/addUser.png" width="450">
</td>
</tr>

<tr>
<td align="center"><b>Assign Book</b></td>
<td align="center"><b>Return Book</b></td>
</tr>

<tr>
<td>
<img src="libraryapp/src/main/webapp/assets/assign_book.png" width="450">
</td>

<td>
<img src="libraryapp/src/main/webapp/assets/return_book.png" width="450">
</td>
</tr>

</table>

---

## 📋 Prerequisites

Before running the project, ensure the following software is installed:

- Java JDK 17 or higher
- Apache Maven
- Apache Tomcat 11
- MySQL Server 8.0 or higher
- MySQL Workbench *(optional, for database management)*

---

## 📂 Project Structure

```text
Library-Management-System
│
├── database/
│   └── db.sql
│
├── libraryapp/
│   ├── src/main/
│   │   ├── java/com/lms/
│   │   │   ├── controller/
│   │   │   ├── dao/
│   │   │   ├── daoImpl/
│   │   │   ├── filter/
│   │   │   ├── pojo/
│   │   │   ├── service/
│   │   │   ├── serviceImpl/
│   │   │   └── util/
│   │   │
│   │   └── webapp/
│   │       ├── assets/
│   │       ├── jsp/
│   │       └── WEB-INF/
│   │
│   ├── pom.xml
│   └── target/
│
└── README.md
```

---

## ⚙️ Installation

### 1. Clone Repository

```bash
git clone https://github.com/pulkitgaur16/Library-Management-System.git

cd Library-Management-System
```

---

### 2. Create Database

Create a MySQL database.

```sql
CREATE DATABASE library_db;
```

Execute

```
database/db.sql
```

to create all required tables.

---

### 3. Configure Database

Database credentials are loaded via environment variables in `DbUtil.java` (never hardcoded). Set the following environment variables locally (or in your cloud platform's dashboard):

```bash
MYSQLHOST=localhost
MYSQLPORT=3306
MYSQLDATABASE=library_db
MYSQLUSER=root
MYSQLPASSWORD=your_local_password
MYSQL_USE_SSL=false
```

> **Local dev shortcut:** `MYSQLHOST` (`localhost`), `MYSQLPORT` (`3306`), `MYSQLDATABASE` (`library_db`), `MYSQLUSER` (`root`), and `MYSQL_USE_SSL` (`false`) fall back to these defaults automatically—locally you only need to set `MYSQLPASSWORD`.

---

### 4. Build Project

```bash
mvn clean package
```

The build generates a WAR file inside:

```
target/
```

---

### 5. Deploy

Copy the generated WAR file into:

```
Tomcat/webapps/
```

Start Apache Tomcat.

Open:

```
http://localhost:8080/libraryapp
```

---

## 🚀 Future Enhancements

- Secure Admin Authentication
- Advanced Search & Filtering
- Email Notifications
- Fine Calculation for Late Returns
- REST API Integration

---

## 🧠 Concepts Used

- MVC Architecture
- DAO Pattern
- Object-Oriented Programming
- JDBC
- Servlets
- JSP
- JSTL
- HTTP Filters
- Prepared Statements
- Exception Handling
- Form Validation

---

## 📈 Project Highlights

- ✅ Enterprise-style MVC Architecture
- ✅ Responsive Bootstrap UI
- ✅ Secure JDBC Database Operations
- ✅ Authentication using Servlet Filters
- ✅ DAO-based Data Access Layer
- ✅ Maven Build Management
- ✅ Clean and Modular Project Structure
- ✅ CRUD Operations for Books and Users
- ✅ Book Issue & Return Workflow
- ✅ MySQL Database Integration

