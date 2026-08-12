# SecureBank Management System

A cross-platform desktop Bank/ATM Management System built with **Java Swing + SQLite + JDBC**.

## Why this edition is easier to run

The earlier project depended on a local MySQL server and IDE-specific settings. This edition uses an embedded SQLite database. The application automatically creates its database on first start.

That means:

- Windows, macOS and Linux are supported.
- Java 8+ is the target.
- No MySQL installation is required.
- No database username/password is required.
- The first page opens directly from `App.java`.
- The database is created automatically in the user's home directory.

## Main features

- Secure card + PIN login
- Three-step customer onboarding
- Automatic account/card/PIN generation
- Deposit
- Cash withdrawal
- Fast cash
- Balance enquiry
- Mini statement
- PIN change
- Logout
- Audit logging
- Transaction reference numbers
- Input validation
- PBKDF2 PIN hashing
- SQLite transactions
- Layered architecture
- Clean Swing UI

## Requirements

Any reasonably modern Java runtime from **Java 8 or later** should work because the source and bytecode target Java 8.

Recommended:
- Java 17 or Java 21 LTS
- Maven 3.8+

The SQLite JDBC dependency is downloaded by Maven automatically.

## Run from IntelliJ IDEA

1. Extract the ZIP.
2. Open the folder containing `pom.xml`.
3. Let IntelliJ import the Maven project.
4. Select a Java 8+ JDK.
5. Open:
   `src/main/java/com/securebank/App.java`
6. Click the green Run button next to `main()`.

The first screen is the **SecureBank Login** page.

## Run from Terminal

From the project root:

```bash
mvn clean package
java -jar target/securebank-management-system-3.0.0-jar-with-dependencies.jar
```

The fat JAR contains the application and SQLite JDBC dependency.

## First login

There are no accounts on a fresh installation.

Click **OPEN NEW ACCOUNT**, complete the three steps, and the application will display:

- Account number
- 16-digit card number
- Temporary 4-digit PIN

Use the generated card and PIN on the Login screen.

## Database location

The application creates:

```text
<user-home>/.securebank/securebank.db
```

Examples:

macOS:
```text
/Users/your-name/.securebank/securebank.db
```

Windows:
```text
C:\Users\your-name\.securebank\securebank.db
```

Linux:
```text
/home/your-name/.securebank/securebank.db
```

You normally do not need to touch this file.

## Database schema

`database/schema.sql` documents the same schema created automatically by the application.

Tables:

- customers
- accounts
- transactions
- audit_logs

## Security notes

This is a portfolio/academic banking simulation, not a production banking core.

The application improves on the original project by:
- never storing a plain PIN
- using PBKDF2 + random salt
- using PreparedStatement
- using BigDecimal for money
- using database transactions
- separating UI, business logic and persistence
- recording audit events

For a real financial system you would additionally need MFA, RBAC, encryption at rest, secrets management, centralized monitoring, rate limiting, HSM/key management, backups, disaster recovery, formal security testing and a server-side API.

## Project architecture

```text
UI
 ↓
Controller
 ↓
Service
 ↓
DAO
 ↓
SQLite
```

See `docs/ARCHITECTURE.md` for details.

## Troubleshooting: account creation

If you are upgrading from an earlier build and see `SQLITE_CONSTRAINT_NOTNULL` mentioning `accounts.created_at`, replace the old project with this fixed build. The account insert now writes the required `created_at` value automatically. No MySQL setup is required.
