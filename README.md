# Retail Inventory System - Hibernate CRUD Operations

A comprehensive demonstration of Hibernate ORM CRUD operations for a retail inventory system.

## Project Overview

This project implements complete CRUD (Create, Read, Update, Delete) operations using Hibernate with JPA annotations for a retail inventory system that manages product details.

## Features

- **Create**: Add new products with name, description, price, and quantity
- **Read**: Retrieve products by ID or get all products
- **Update**: Update price or quantity of existing products
- **Delete**: Remove discontinued products from the database

## ID Generation Strategies

The project demonstrates three different ID generation strategies:

1. **AUTO** (`GenerationType.AUTO`): Hibernate chooses the best strategy based on the database dialect
2. **IDENTITY** (`GenerationType.IDENTITY`): Uses database auto-increment column
3. **SEQUENCE** (`GenerationType.SEQUENCE`): Uses database sequence to generate unique IDs

## Project Structure

```
inventory-hibernate/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── retail/
│       │           ├── dao/
│       │           │   └── ProductDAO.java
│       │           ├── entity/
│       │           │   ├── Product.java (AUTO strategy)
│       │           │   ├── ProductIdentity.java (IDENTITY strategy)
│       │           │   └── ProductSequence.java (SEQUENCE strategy)
│       │           ├── main/
│       │           │   ├── InventoryManagementSystem.java
│       │           │   └── IDGenerationDemo.java
│       │           └── util/
│       │               └── HibernateUtil.java
│       └── resources/
│           └── hibernate.cfg.xml
```

## Technologies Used

- Java 11
- Hibernate 5.6.15.Final
- H2 Database (In-memory)
- Maven

## Prerequisites

- JDK 11 or higher
- Maven 3.6 or higher

## Building the Project

```bash
mvn clean compile
```

## Running the Application

### Run the main CRUD demonstration:
```bash
mvn exec:java -Dexec.mainClass="com.retail.main.InventoryManagementSystem"
```

### Run the ID Generation strategies demonstration:
```bash
mvn exec:java -Dexec.mainClass="com.retail.main.IDGenerationDemo"
```

## Entity Fields

| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary key (auto-generated) |
| name | String | Product name |
| description | String | Product description |
| price | Double | Product price |
| quantity | Integer | Available quantity |

## Example Output

```
===========================================
  Retail Inventory System - Hibernate CRUD
===========================================

>>> STEP 1: Creating new products...

Hibernate: insert into products (description, price, product_name, quantity, product_id) values (?, ?, ?, ?, ?)
Product created successfully with ID: 1
...
```

## GitHub Repository

This project is pushed to: https://github.com/SuryaGanesh284/FSAD-Skill.git

## License

This project is for educational purposes.
