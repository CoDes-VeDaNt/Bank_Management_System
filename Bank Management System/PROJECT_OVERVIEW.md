# Project Overview

## Project name
SecureBank Management System

## Category
Desktop Banking / ATM Simulation

## Technologies
- Java Swing
- JDBC
- SQLite
- Maven
- PBKDF2-HMAC-SHA256

## Why SQLite instead of MySQL?
The original version required MySQL and manual connection credentials. SQLite makes this edition portable and self-contained. A real company backend can later replace SQLite through the DAO layer.

## Core flow

```text
App
 ↓
LoginFrame
 ├── Sign In → AuthController → AuthService → DAO → SQLite
 └── New Account → SignupFrame → SignupController
                                  ↓
                           OnboardingService
                                  ↓
                              DAO → SQLite

Dashboard
 ├── Deposit → AccountService
 ├── Withdrawal → AccountService
 ├── Fast Cash → AccountService
 ├── Balance → AccountService
 ├── Statement → TransactionDao
 ├── PIN Change → AccountService
 └── Logout
```

## Improvements over a beginner ATM project

1. UI code is separated from business rules.
2. Database code is separated from UI.
3. SQL uses prepared statements.
4. PINs are hashed.
5. Financial amounts use BigDecimal.
6. Deposit/withdrawal operations commit or roll back as a unit.
7. Transactions have unique reference numbers.
8. Audit events are stored.
9. The app works without a local MySQL server.
10. The source targets Java 8 so it can run on newer Java releases.
11. The layout uses Swing layout managers instead of fixed coordinates.
12. Documentation explains each layer.
