# Inventory Management System

A command-line Inventory Management System built in Java to practice Object-Oriented Programming, Java Collections, and File Handling.

The application allows users to manage products, update inventory, search items, generate reports, and save data between program runs.

## Features

- Add, update, and remove products
- Restock and sell products
- Search by ID, name, or category
- Sort products by name, quantity, or total value
- Low stock alerts
- Category-wise inventory summary
- Save and load inventory from files
- Transaction logging
- Export inventory report

## Project Structure

```
src/inventory/
├── Product.java      // Product model
├── Inventory.java    // Inventory operations
├── FileHandler.java  // File handling
└── Main.java         // CLI interface
```

## Data Structures

- **HashMap<String, Product>** for fast product lookup using product IDs.
- **ArrayList<Product>** for sorting and generating reports using Comparators.

## Technologies Used

- Java
- Object-Oriented Programming
- HashMap
- ArrayList
- File I/O
- Exception Handling

## How to Run

```bash
javac -d out src/inventory/*.java
java -cp out inventory.Main
```

Requires **Java 11+**.

## What I Learned

- Designing a project using multiple classes
- Working with Java Collections
- Implementing CRUD operations
- Reading and writing files
- Applying OOP principles to organize code
