# File-by-file guide

## Root

### `pom.xml`
Maven build configuration and the SQLite JDBC dependency. It targets Java 8 bytecode so newer Java versions can run it.

### `README.md`
Complete setup, run and feature documentation.

### `.gitignore`
Prevents IDE files, compiled output, local database files and logs from being committed.

## `src/main/java/com/securebank`

### `App.java`
**START HERE.** Main entry point. Initializes the database and opens `LoginFrame`.

### `config/AppConfig.java`
Stores application constants such as the application name and database path.

### `controller/AuthController.java`
Handles login actions and opens the dashboard.

### `controller/AccountController.java`
Coordinates deposit, withdrawal, PIN change and refresh operations.

### `controller/SignupController.java`
Coordinates new customer registration.

### `dao/AccountDao.java`
Reads and updates account data.

### `dao/CustomerDao.java`
Creates and reads customer records.

### `dao/TransactionDao.java`
Creates and reads transaction history.

### `dao/AuditDao.java`
Stores audit events.

### `model/Account.java`
Account information.

### `model/Customer.java`
Customer information.

### `model/BankTransaction.java`
Transaction information.

### `model/Session.java`
Represents the currently authenticated customer.

### `security/PinHasher.java`
Hashes and verifies PINs using PBKDF2.

### `service/AuthService.java`
Authentication business logic.

### `service/AccountService.java`
Deposit, withdrawal, balance and PIN business logic.

### `service/OnboardingService.java`
Three-step account creation and credential generation.

### `service/DatabaseInitializer.java`
Creates the SQLite database and tables automatically.

### `ui/LoginFrame.java`
**FIRST SCREEN.** Card/PIN login and new-account button.

### `ui/DashboardFrame.java`
Main banking dashboard.

### `ui/SignupFrame.java`
Three-step customer onboarding.

### `ui/DepositFrame.java`
Deposit amount screen.

### `ui/WithdrawFrame.java`
Cash withdrawal screen.

### `ui/FastCashFrame.java`
Preset withdrawal amounts.

### `ui/MiniStatementFrame.java`
Last 10 transactions in a table.

### `ui/PinChangeFrame.java`
Change PIN screen.

### `ui/FrameBase.java`
Common JFrame settings.

### `util/Ui.java`
Common colors, buttons, formatting and message dialogs.

## `src/main/resources`

### `app.properties`
Optional application configuration reference.

## `database/schema.sql`
Human-readable copy of the schema. The application also creates the schema automatically.

## `docs`
Architecture and this file guide.
