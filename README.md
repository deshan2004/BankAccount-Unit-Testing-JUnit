# BankAccount System - Unit Testing Suite (JUnit 5)

This repository contains the Java implementation and a comprehensive unit testing project for a **BankAccount system**. The project focuses on verifying core business logic, validation structures, and strict error handling using the **JUnit 5 (Jupiter)** framework.

Developed as part of the **Software Testing (IT2203)** module at **CINEC Campus**.

---

## 🏛️ System Overview

The core application consists of a `BankAccount` class designed to manage a user's balance with standard operations like initial setup, deposits, and withdrawals. The system enforces strict business rules to prevent data corruption and unexpected crashes.

### Core Rules Implemented:
* Initial balance cannot be negative.
* Deposits must be greater than zero.
* Withdrawals must be greater than zero and cannot exceed the current available balance.

---

## 🧪 Test Scenarios Covered

The test suite in `BankAccountTest.java` targets 100% logic coverage divided into functional verification and edge-case handling:

### 🔹 Part A: Basic Testing (Functional Verification)
1. **Account Creation:** Verifies that an account initializes correctly when provided with a valid balance.
2. **Deposit Operation:** Ensures that a valid deposit amount increases the total account balance accurately.
3. **Withdrawal Operation:** Validates that a successful withdrawal correctly reduces the balance.
4. **Balance Retrieval:** Confirms that `getBalance()` accurately returns the stored state value.

### 🔸 Part B: Exception Testing (Robustness & Edge Cases)
1. **Negative Initialization:** Ensures an `IllegalArgumentException` is thrown if someone tries to create an account with a negative balance.
2. **Negative Deposit:** Checks that depositing a negative amount is blocked and triggers an error.
3. **Over-Withdrawal:** Assures that attempting to withdraw more money than the available balance throws an "Insufficient funds" exception.
4. **Negative Withdrawal:** Verifies that withdrawing a negative value is restricted and properly caught by the exception handler.

---

## 🛠️ Tech Stack & Tools

* **Language:** Java (JDK 17 or higher)
* **Testing Framework:** JUnit 5 (Jupiter)
* **IDE:** JetBrains IntelliJ IDEA

---

## 📊 Test Execution & Results

The test suite was fully executed within the IntelliJ environment, achieving a perfect pass rate:

* **Total Tests Run:** 8
* **Passed Tests:** 8
* **Execution Time:** 80 ms
* **Process Exit Code:** `0` (Success)

All functional and security checks passed successfully without causing any logical breakdowns or thread crashes.

---

## 📂 Project Structure

```text
├── src/
│   └── testing/
│       ├── BankAccount.java        # Core Business Logic Class
│       └── BankAccountTest.java    # JUnit 5 Unit Test Suite
├── Report.pdf                      # Complete Testing Report Document
└── README.md                       # Documentation
