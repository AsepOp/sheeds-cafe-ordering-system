# ☕ Sheeds Cafe Ordering System

A web-based cafe ordering and management system developed for Sheeds Cafe using Java, JSP, Servlets, and MySQL.

The system provides customers with a digital platform to explore the cafe menu, place orders, and submit reviews. It also includes an administrative interface for managing menu items, customer orders, reviews, and customer enquiries.

## 📌 Project Overview

The Sheeds Cafe Ordering System aims to improve the traditional cafe ordering process by introducing a centralized web-based platform.

The application provides separate functionalities for customers and administrators, allowing customers to interact with the cafe while administrators manage daily operations through an administrative dashboard.

## ✨ Features

### 👤 Customer Features

- **User Registration** – Create a customer account.
- **User Authentication** – Securely access the system through the login interface.
- **Menu Browsing** – Explore available food and beverage items.
- **Online Ordering** – Submit food and beverage orders.
- **Order Selection** – Specify order quantities and order types.
- **Customer Reviews** – Submit ratings and feedback.
- **Review Management** – Edit and manage submitted reviews.
- **Contact Us** – Send enquiries and messages to the cafe.

### 🔐 Administrator Features

- **Admin Dashboard** – Access administrative functions.
- **Menu Management** – Add and remove menu items and manage their availability.
- **Order Management** – View customer orders, update order statuses, and delete orders.
- **Review Management** – View and manage customer reviews.
- **Inbox Management** – View and manage customer enquiries.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend application development |
| JSP | Dynamic web page rendering |
| Java Servlets | Handle application requests and business logic |
| MySQL | Database management |
| JDBC | Database connectivity |
| JSTL | JSP standard tag library |
| HTML5 | Web page structure |
| CSS3 | Interface styling |
| Apache Tomcat | Web application server |
| NetBeans IDE | Development environment |
| Apache Ant | Project building and deployment |

## 🚀 Getting Started

### Prerequisites

Before running the application, ensure you have installed:

- Java Development Kit (JDK)
- Apache NetBeans IDE
- Apache Tomcat 8 or a compatible Servlet 4.0 environment
- MySQL Server
- MySQL Connector/J
- JSTL 1.2

### 1. Clone the Repository

```bash
git clone https://github.com/AsepOp/sheeds-cafe-ordering-system.git
```

### 2. Open the Project

1. Launch Apache NetBeans.
2. Select **File → Open Project**.
3. Navigate to the cloned project directory.
4. Open the `sheeds_revamp` project.

### 3. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE s76149_sheeds_db;
```

The application uses the following database tables:

- `users`
- `menu`
- `orders`
- `reviews`
- `messages`

Create the required tables and columns according to the SQL queries in the DAO classes.

**Note:** The database schema is not included in the current repository archive.

### 4. Configure Database Connectivity

Update the database connection settings in:

```text
src/java/com/sheeds/util/DBConnection.java
```

Configure your:

- MySQL hostname
- Database name
- MySQL username
- MySQL password

Do not commit database passwords or other credentials to GitHub.

### 5. Configure Dependencies

Ensure the project has the required libraries:

- MySQL Connector/J
- JSTL 1.2

Configure their classpaths through NetBeans if necessary.

### 6. Run the Application

1. Start your MySQL server.
2. Start Apache Tomcat.
3. Right-click the project in NetBeans.
4. Select **Run**.
5. Access the application through your browser.

## 📂 Main Application Components

| Component | Responsibility |
|---|---|
| Controller | Processes HTTP requests and application actions |
| DAO | Handles database operations |
| Model | Represents application data |
| JSP | Displays the customer and administrator interfaces |
| DBConnection | Establishes MySQL database connections |

## 🎯 Project Objectives

1. Develop a centralized online ordering platform for Sheeds Cafe.
2. Simplify the food and beverage ordering process.
3. Provide administrators with efficient order and menu management.
4. Allow customers to share feedback through a review system.
5. Improve the organization of cafe operations through digital management.

## 👨‍💻 Developer

Developed as an academic web application development project.

## 📄 License

This project is intended for educational and demonstration purposes.
