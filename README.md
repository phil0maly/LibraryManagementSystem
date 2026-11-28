# Library Management System

## Project Overview

A Java-based Library Management System designed to manage library inventory, member accounts, book borrowing, returns, overdue fines, and payments through a PostgreSQL relational database.

Originally developed as a Computer Science database project at the University of North Florida, this application is being modernized into a full-stack web application.

## Technologies

- Java 17
- PostgreSQL 17
- JDBC (Java Database Connectivity)
- SQL and PL/pgSQL
- IntelliJ IDEA
- Git and GitHub

## Core Functionality

- Database schema initialization and existence verification
- Library member registration
- Book inventory management
- Book borrowing with automatic due date calculation
- Book returns and inventory adjustments
- Automatic overdue fine calculation
- Fine payment processing
- Book searches by title, author, and genre
- Member borrowing history retrieval
- Interactive menu-driven console interface

## Database Architecture

The relational database consists of six interconnected tables:

| Table | Purpose |
|---|---|
| Authors | Author information |
| Books | Book inventory and availability |
| Members | Library member accounts |
| Borrowings | Borrowing and return records |
| Fines | Overdue charges and payment status |
| Payments | Financial transaction records |

The database implements primary keys, foreign keys, composite keys, identity columns, and relational integrity constraints.

## Software Engineering Concepts

- Object-oriented programming
- Encapsulation
- Relational database design
- Database normalization
- JDBC connectivity
- Parameterized SQL queries using prepared statements
- PostgreSQL stored functions
- Exception handling
- Environment-based database credential configuration
- Version control

## Database Functions

Business logic is implemented through PostgreSQL stored functions:

- `borrowBook()` — Processes book borrowing and adjusts inventory.
- `returnBook()` — Processes book returns and restores inventory.
- `calculateFine()` — Calculates overdue charges.
- `payFine()` — Processes fine payments and updates payment status.

## Current Development Status

The console-based application is operational. Core database operations have been manually tested, with database records verified independently using pgAdmin.

## Development Roadmap

- [x] Relational database implementation
- [x] Java data models
- [x] JDBC database integration
- [x] PostgreSQL stored functions
- [x] Core functionality testing
- [x] Interactive console interface
- [x] GitHub repository integration
- [ ] Maven dependency management
- [ ] Spring Boot integration
- [ ] Vaadin web interface
- [ ] Automated unit and integration testing
- [ ] Application deployment

## Author

**J. Michael Cogdell**

Computer Science Student | University of North Florida

Independently designed and developed as an academic project and expanded as a software engineering portfolio application.
    
