# Java Bank Account Simulation

This project is a simple command-line application built in Java to simulate basic banking operations. It was developed as a submission for the **Java Developer Internship Task 5**, with a focus on demonstrating a strong understanding of fundamental Object-Oriented Programming (OOP) principles.

## Features

* **Account Creation**: Instantiate a bank account with a specified initial balance.
* **Deposit Funds**: Add money to the account, with validation to ensure the deposit amount is positive.
* **Withdraw Funds**: Remove money from the account, with validation for positive amounts and checks for sufficient balance.
* **Transaction History**: Automatically maintain and display a complete, timestamped log of all successful transactions.
* **Balance Inquiry**: View the final account balance after all operations.

## Core OOP Concepts Implemented

This project is built upon the following core Java and OOP concepts:

* **Classes and Objects**: The application is structured around classes that model real-world entities:
    * `Account`: The blueprint for a bank account, defining its state and behavior.
    * `Transaction`: A model for a single financial transaction, holding its details.
    * `BankApp`: The main driver class that creates objects and runs the simulation.
* **Encapsulation**: The `Account` class's core data (like `balance` and `transactionHistory`) is kept `private`. All access and modifications are handled through `public` methods (`deposit()`, `withdraw()`, `getBalance()`), protecting the data's integrity.
* **Constructors**: Used to initialize `Account` and `Transaction` objects into a valid starting state.
* **Methods**: The behavior of an `Account` is defined by its methods, such as `deposit(double amount)` and `withdraw(double amount)`.
* **Data Structures**: An `ArrayList<Transaction>` is used within the `Account` class to dynamically store and manage the list of all transactions.

## How to Compile and Run

You will need a Java Development Kit (JDK) installed on your system to run this project.

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME.git](https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME.git)
    ```

2.  **Navigate to the Project Directory:**
    ```bash
    cd YOUR_REPOSITORY_NAME
    ```

3.  **Compile the Java Source Files:**
    Open a terminal or command prompt in the project's root directory and run the following command:
    ```bash
    javac Transaction.java Account.java BankApp.java
    ```

4.  **Run the Application:**
    Execute the main application class:
    ```bash
    java BankApp
    ```

