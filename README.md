Product Management & Order Processing System (Backend)
 Overview

This project is a Product Management & Order Processing System built using Spring Boot.
It supports role-based access, inventory validation, and secure order placement.

The system follows a layered architecture and focuses on core backend functionality, as required for the assignment.

 Roles & Responsibilities
 USER

View products by category

Add / update / remove cart items

Add delivery address

Checkout and place order (only if inventory is available)

 ADMIN

Add and update products

Enable / disable products

Manage product inventory

Assign products to categories

SUPER ADMIN

All ADMIN permissions

Manage users and roles

Manage categories

View all orders

Tech Stack

Java 21

Spring Boot

Spring Data JPA

Spring Security

Hibernate

MySQL

Postman

Project Architecture
controller
 ├── user
 ├── admin
 └── superadmin

service
 ├── impl

repository

entity

exception
 ├── custom exceptions
 └── GlobalExceptionHandler

security
 ├── SecurityConfig
 └── CustomUserDetailsService

 Database Tables

users

role

users_roles

category

product

inventory

cart

cart_item

orders

order_item

address

 Security

HTTP Basic Authentication

Role-based authorization using @PreAuthorize

Users loaded from database using CustomUserDetailsService

Passwords stored in plain text (for demo/assignment purpose only)

 In production, passwords should be encrypted.

Application Configuration

Update application.properties:

spring.application.name=product-orders

server.port=1423

spring.datasource.url=jdbc:mysql://localhost:3306/product_order_inventory
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

 How to Run the Project
 Prerequisites

Java 21 installed

MySQL installed and running

Maven installed

Git installed

 Step 1: Clone the Repository
git clone https://github.com/your-username/product_orders_task.git
cd product_orders_task

Step 2: Create Database in MySQL
CREATE DATABASE product_order_inventory;

 Step 3: Configure Database Credentials

Update application.properties with your MySQL username and password.

 Step 4: Build the Project
mvn clean install

 Step 5: Run the Application
mvn spring-boot:run


or run the main class:

ProductOrdersApplication.java

 Step 6: Verify Application

Open browser:

http://localhost:1423


Use Postman to test APIs.

 API Endpoints
 SUPER ADMIN APIs
Method	Endpoint	Description
POST	/super-admin/categories	Add category
GET	/super-admin/orders	View all orders
PUT	/super-admin/users/{id}/role	Assign role
 ADMIN APIs
Method	Endpoint	Description
POST	/admin/products	Add product
PUT	/admin/products/{id}	Update product
PUT	/admin/products/{id}/status	Enable / Disable product
PUT	/admin/inventory/{productId}	Update inventory
 USER APIs
Method	Endpoint	Description
GET	/products/category/{id}	View products
POST	/cart/add	Add item to cart
GET	/cart	View cart
PUT	/cart/update/{id}	Update cart item
DELETE	/cart/remove/{id}	Remove cart item
POST	/orders/checkout	Place order
POST	/address	Add address
Sample Credentials (Postman – Basic Auth)
Role	Email	Password
USER	user@test.com
	password123
ADMIN	admin@test.com
	password123
SUPER ADMIN	super@test.com
	password123
 Error Handling

Custom exceptions implemented

Centralized handling using @ControllerAdvice

Proper HTTP status codes returned

 Key Highlights

 Role-based access control
 Inventory validation before checkout
 Clean layered architecture
 Secure authentication
 Fully tested using Postman

