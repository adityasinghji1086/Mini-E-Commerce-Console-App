# 🛒 Mini E-Commerce Console App

A Java-based console application that simulates a simple e-commerce shopping system. Users can browse products, add or remove products from their shopping cart, manage product quantities, generate bills, and view previous order history.

This project is developed using Core Java concepts such as Object-Oriented Programming (OOP), ArrayList, Collections, Exception Handling, and File Handling.

## ✨ Features

- 👀 **View Products:** Display all available products with their ID, name, and price.
- ➕ **Add to Cart:** Add products to the shopping cart using Product ID.
- ➖ **Remove from Cart:** Remove products or decrease their quantity.
- 🛒 **View Shopping Cart:** Display selected products, quantity, price, and subtotal.
- 💰 **Checkout & Bill Generation:** Calculate the total amount and generate a shopping bill.
- 💾 **Save Orders:** Store order details permanently in a text file.
- 📜 **Order History:** View previously placed orders.
- 🔄 **Quantity Management:** Automatically increase product quantity when the same product is added again.
- 🖥️ **Menu-Driven Interface:** Easy-to-use console-based navigation.
- ⚠️ **Input Validation:** Handle invalid inputs and exceptions.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Java Collections Framework
- File Handling
- Exception Handling
- BufferedReader & BufferedWriter
- FileReader & FileWriter
- Scanner
- VS Code

## 📁 Project Structure

```text
Mini-E-Commerce-Console-App/
│
├── Product.java
├── ECommerceApp.java
├── orders.txt
└── README.md
```

**File Description:**

- `Product.java` – Defines the Product class with product ID, name, price, constructors, and getter methods.
- `ECommerceApp.java` – Contains the main application logic, shopping cart, billing system, and file handling operations.
- `orders.txt` – Stores order history after successful checkout.
- `README.md` – Project documentation.

## 🚀 How to Run the Project

### 1. Prerequisites

Make sure Java JDK is installed on your system.

Check Java installation:

```bash
java -version
```

Check Java compiler:

```bash
javac -version
```

### 2. Clone the Repository

```bash
git clone <your-github-repository-link>
```

### 3. Navigate to Project Folder

```bash
cd Mini-E-Commerce-Console-App
```

### 4. Compile Java Files

```bash
javac Product.java ECommerceApp.java
```

### 5. Run the Application

```bash
java ECommerceApp
```

## 🖥️ Application Menu

```text
========== MINI E-COMMERCE STORE ==========

1. View Products
2. Add Product to Cart
3. Remove Product from Cart
4. View Shopping Cart
5. Checkout and Generate Bill
6. View Order History
7. Exit

===========================================

Enter your choice:
```

## 📦 Sample Products

| Product ID | Product Name | Price |
|---|---|---:|
| 101 | Laptop | ₹55,000 |
| 102 | Headphones | ₹1,500 |
| 103 | Keyboard | ₹800 |
| 104 | Mouse | ₹500 |
| 105 | Monitor | ₹12,000 |

## 💰 Sample Bill

```text
==================== YOUR BILL ====================

Order Date: 18-12-2026

Product         Quantity    Price       Subtotal

Laptop          2           55000       110000
Mouse           1           500         500

----------------------------------------------------
Grand Total: Rs. 110500.00
====================================================

Order saved successfully in orders.txt.
Checkout completed. Your cart is now empty.
```

## 🧠 Concepts Practiced

This project helped me understand and implement the following Java concepts:

- **Classes & Objects:** Creating and working with Product and CartItem objects.
- **Constructors:** Initializing product and cart item objects.
- **Encapsulation:** Using private variables and public getter methods.
- **ArrayList:** Managing products and shopping cart items dynamically.
- **Loops:** Iterating through product and cart collections.
- **Conditional Statements:** Implementing business logic using if-else.
- **Switch Statement:** Creating a menu-driven application.
- **Methods:** Dividing application functionality into reusable methods.
- **File Handling:** Saving and reading order history using text files.
- **Exception Handling:** Handling invalid inputs and file-related errors.
- **Date & Time API:** Recording order date and time.
- **Business Logic:** Implementing shopping cart management and billing calculations.

## 📚 Learning Outcomes

After completing this project, I learned how to:

- Develop a console-based e-commerce application using Java.
- Apply OOP principles in a practical project.
- Work with ArrayList to manage dynamic data.
- Implement shopping cart functionality.
- Calculate product subtotals and generate bills.
- Perform file read and write operations.
- Store order history permanently using File Handling.
- Handle invalid user inputs and exceptions.
- Build a menu-driven application using Core Java.

## 🔮 Future Improvements

The following features can be added to enhance the application:

- 👤 User Registration and Login System
- 📦 Inventory and Stock Management
- 🎟️ Discount Coupons
- 🧾 GST Calculation
- 💳 Payment Gateway Simulation
- 🗄️ Database Integration using MySQL
- 🔐 Password Authentication
- 📊 Admin Dashboard
- 🌐 Convert Console Application into a Web Application using Spring Boot

## 👨‍💻 Author

**Aditya Singh**

B.Tech Student | Computer Science (Data Science)

GitHub: [Aditya Singh](https://github.com/adityasinghji1086)

LinkedIn: [Aditya Singh](https://linkedin.com/in/aditya-singh-614924363)

---

⭐ If you find this project useful, feel free to explore and improve it!

**Built with ❤️ using Java.**
