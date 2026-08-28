# ShopSphere

A Java-based e-commerce backend application for managing products and performing database operations using JDBC and PostgreSQL.

## Overview

ShopSphere is a backend-focused Java project designed to practice and demonstrate core backend development concepts, including object-oriented programming, layered architecture, JDBC, PostgreSQL database interaction, exception handling, and batch database operations.

The project follows a modular structure that separates application logic, business logic, and database access.

## Tech Stack

- Java
- JDBC
- PostgreSQL
- Maven
- Git & GitHub

## Features

- Product management
- Add products to the database
- Retrieve product information
- Update product information
- Delete products
- Product validation
- Custom exception handling
- PostgreSQL database integration
- Parameterized SQL queries using `PreparedStatement`
- Batch database operations
- Layered service/repository architecture

## Project Structure

```text
ShopSphere/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── connection/
│   │   └── DBConnection.java
│   │
│   ├── exception/
│   │   ├── DuplicateProductException.java
│   │   ├── InvalidCategoryException.java
│   │   ├── InvalidDescriptionException.java
│   │   ├── InvalidPriceException.java
│   │   ├── InvalidProductNameException.java
│   │   ├── InvalidQuantityException.java
│   │   └── InvalidRatingException.java
│   │
│   ├── interfaces/
│   │   └── ProductOperations.java
│   │
│   ├── model/
│   │   └── Product.java
│   │
│   ├── repository/
│   │   └── ProductDAO.java
│   │
│   └── service/
│       └── ProductService.java
│
├── products.txt
├── pom.xml
├── .gitignore
└── README.md
