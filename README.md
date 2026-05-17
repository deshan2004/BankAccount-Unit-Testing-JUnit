# BankAccount System - Unit Testing Suite (JUnit 5)

This repository contains the Java implementation and comprehensive unit testing project for a **BankAccount system**. [cite_start]The project focuses on verifying core business logic, validation structures, and strict error handling using the **JUnit 5 (Jupiter)** framework[cite: 4, 5, 16].

[cite_start]Developed as part of the **Software Testing (IT2203)** module at **CINEC Campus**[cite: 1, 2, 3].

---

## 🏛️ System Overview

[cite_start]The core application consists of a `BankAccount` class designed to manage a user's balance with standard operations like initial setup, deposits, and withdrawals[cite: 15]. [cite_start]The system enforces strict business rules to prevent data corruption and unexpected crashes[cite: 16].

### Core Rules Implemented:
* [cite_start]Initial balance cannot be negative [cite: 23-24].
* [cite_start]Deposits must be greater than zero [cite: 28-29].
* [cite_start]Withdrawals must be greater than zero and cannot exceed the current available balance [cite: 33-35, 37-38].

---

## 🧪 Test Scenarios Covered

[cite_start]The test suite in `BankAccountTest.java` targets 100% logic coverage divided into functional verification and edge-case handling[cite: 51, 163]:

### 🔹 Part A: Basic Testing (Functional Verification)
1.  [cite_start]**Account Creation:** Verifies that an account initializes correctly when provided with a valid balance[cite: 54].
2.  [cite_start]**Deposit Operation:** Ensures that a valid deposit amount increases the total account balance accurately [cite: 61-62].
3.  [cite_start]**Withdrawal Operation:** Validates that a successful withdrawal correctly reduces the balance [cite: 71-72].
4.  [cite_start]**Balance Retrieval:** Confirms that `getBalance()` accurately returns the stored state value [cite: 82-83].

### 🔸 Part B: Exception Testing (Robustness & Edge Cases)
1.  [cite_start]**Negative Initialization:** Ensures an `IllegalArgumentException` is thrown if someone tries to create an account with a negative balance[cite: 93, 99].
2.  [cite_start]**Negative Deposit:** Checks that depositing a negative amount is blocked and triggers an error[cite: 101, 111].
3.  [cite_start]**Over-Withdrawal:** Assures that attempting to withdraw more money than the available balance throws an "Insufficient funds" exception [cite: 113, 122-123].
4.  [cite_start]**Negative Withdrawal:** Verifies that withdrawing a negative value is restricted and properly caught by the exception handler[cite: 124, 134].

---

## 🛠️ Tech Stack & Tools

* **Language:** Java (JDK 17 or higher)
* [cite_start]**Testing Framework:** JUnit 5 (Jupiter) [cite: 50]
* [cite_start]**IDE:** JetBrains IntelliJ IDEA [cite: 137, 148]

---

## 📊 Test Execution & Results

[cite_start]The test suite was fully executed within the IntelliJ environment, achieving a perfect pass rate[cite: 163]:

* [cite_start]**Total Tests Run:** 8 [cite: 163]
* [cite_start]**Passed Tests:** 8 [cite: 163]
* [cite_start]**Execution Time:** 80 ms [cite: 166]
* [cite_start]**Process Exit Code:** `0` (Success) [cite: 157, 167]

[cite_start]All functional and security checks passed successfully without causing any logical breakdowns or thread crashes[cite: 162, 163].

---

## 📂 Project Structure

```text
├── src/
│   └── testing/
│       ├── BankAccount.java        # Core Business Logic Class
│       └── BankAccountTest.java    # JUnit 5 Unit Test Suite
├── Report.pdf
│                                   # Complete Testing Report Document
└── README.md                       # Documentation
