# START HERE

## The first page

The first page is:

```text
src/main/java/com/securebank/ui/LoginFrame.java
```

But you should **run `App.java`**, not `LoginFrame.java`.

### App.java

Path:

```text
src/main/java/com/securebank/App.java
```

`App.java` is the application entry point:

```text
App.java
   ↓
DatabaseInitializer
   ↓
LoginFrame
   ↓
SecureBank Login
```

### First screen

When it starts you will see:

```text
SECUREBANK
Bank Management & ATM System

Card Number
[________________]

4-digit PIN
[________________]

[ SIGN IN ]

[ OPEN NEW ACCOUNT ]
```

For the first run, click:

**OPEN NEW ACCOUNT**

Complete the three pages. The system generates a test card and PIN.

Then use those credentials on the Login page.

## Easiest IntelliJ steps

1. Extract the ZIP.
2. IntelliJ → Open.
3. Select the folder containing `pom.xml`.
4. Wait for Maven to finish loading.
5. Use Java 8 or newer.
6. Open `src/main/java/com/securebank/App.java`.
7. Click the green ▶ next to `main`.
8. The Login page opens automatically.

## Easiest terminal steps

```bash
cd SecureBank-CrossPlatform
mvn clean package
java -jar target/securebank-management-system-3.0.0-jar-with-dependencies.jar
```

No MySQL Workbench is required.
