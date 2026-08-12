# SecureBank Architecture

## 1. Entry point

`App.java`

Responsibilities:
- configure Swing
- initialize the database
- open the first page (`LoginFrame`)

## 2. UI layer

Package:
`com.securebank.ui`

Contains Swing windows only. UI classes should not contain SQL.

Examples:
- LoginFrame
- DashboardFrame
- SignupFrame
- DepositFrame
- WithdrawFrame
- FastCashFrame
- MiniStatementFrame
- PinChangeFrame

## 3. Controller layer

Package:
`com.securebank.controller`

Connects user actions to services. This keeps button event code small and makes the UI easier to change.

## 4. Service layer

Package:
`com.securebank.service`

Contains business rules:
- authentication
- account creation
- deposit
- withdrawal
- PIN change

Services coordinate DAO calls and database transactions.

## 5. DAO layer

Package:
`com.securebank.dao`

Contains JDBC code only.

Examples:
- AccountDao
- CustomerDao
- TransactionDao
- AuditDao

## 6. Model layer

Package:
`com.securebank.model`

Contains simple domain objects:
- Account
- Customer
- BankTransaction
- Session

## 7. Security

`PinHasher.java`

Uses PBKDF2 with HMAC-SHA256, a random salt and constant-time comparison.

## 8. Database

SQLite is embedded. The app creates:

```text
customers  1 ---- * accounts
accounts   1 ---- * transactions
accounts   1 ---- * audit_logs
```

Money operations use a SQLite transaction:

```text
BEGIN
  lock/transaction boundary
  read account
  validate balance
  update balance
  insert transaction
  insert audit event
COMMIT

On failure:
ROLLBACK
```

## Why this structure is company-style

A screen can change without rewriting database code. A database implementation can later be replaced with MySQL/PostgreSQL behind the DAO layer. Business rules remain in services.

For a larger organization, the same service/API contracts can later be moved behind a REST backend.
