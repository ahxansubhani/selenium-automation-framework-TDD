# Oracle AP SELENIUM Automation Framework

**Author:** Muhammad Ahsan Subhani

Java Selenium automation framework for Oracle AP (Accounts Payable) using Maven, TestNG, and Page Object Model (POM).

---

## Prerequisites (Windows)

### 1. Install Chocolatey

Chocolatey is a package manager for Windows. Use it to install Java and Maven.

**Option A – PowerShell (Run as Administrator):**

```powershell
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
```

**Option B – CMD (Run as Administrator):**

```cmd
@"%SystemRoot%\System32\WindowsPowerShell\v1.0\powershell.exe" -NoProfile -InputFormat None -ExecutionPolicy Bypass -Command "iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))"
```

Close and reopen the terminal after installation. Verify:

```powershell
choco --version
```

---

### 2. Install Java (JDK 8)

Using Chocolatey:

```powershell
choco install openjdk8 -y
```

Or install [Oracle JDK 8](https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html) / [Adoptium OpenJDK 8](https://adoptium.net/) manually.

Verify:

```powershell
java -version
javac -version
```

Ensure `JAVA_HOME` is set (Chocolatey often sets it; if not, point it to your JDK install folder).

---

### 3. Install Maven

Using Chocolatey:

```powershell
choco install maven -y
```

Or download from [Maven Apache](https://maven.apache.org/download.cgi) and add `bin` to `PATH`.

Verify:

```powershell
mvn -version
```

---

## Running the Tests

From the project root (where `pom.xml` is):

```bash
mvn clean install test
```

- `clean` – removes previous build output  
- `install` – builds the project and installs the artifact  
- `test` – runs TestNG tests using `testng.xml`

---

## Framework Structure

```
src/
├── main/java/
│   ├── Drivers/           # Browser driver setup (e.g. Chrome)
│   ├── PageObjects/       # POM – UI pages and locators
│   │   ├── Login.java
│   │   ├── Header.java
│   │   ├── Invoices.java
│   │   └── Template/       # JSON templates for test data
│   │       ├── HeaderJsonTemplate.java
│   │       └── InvoiceJsonTemplate.java
│   ├── Reports/           # ExtentReports (ExtentManager)
│   └── Services/           # Reusable logic
│       ├── Action.java    # UI actions (click, type, etc.)
│       ├── Verification.java
│       ├── CommonFunc.java
│       ├── Faker.java     # Test data generation
│       ├── GlobalVariables.java
│       └── GlobalVariablesManager.java
│
├── main/resources/        # e.g. log4j2.properties
│
└── test/java/
    ├── Controller/
    │   ├── BaseController.java   # Suite/test lifecycle, browser init, retry, Extent
    │   └── Listener.java        # TestNG listener
    └── Test_Invoice.java       # Invoice test class
```

**Configuration:**

- `testng.xml` – TestNG suite (references `Test_Invoice`)
- `pom.xml` – Maven build, Surefire plugin, dependencies (TestNG, Selenium, ExtentReports, Faker, etc.)
- `application.Properties` / `log4j2.properties` – app and logging config

---

## Test Cases Implemented

### Suite: Oracle AP Automation

| Test Class     | Method        | Description |
|----------------|---------------|-------------|
| **Test_Invoice** | `createInvoice` | End-to-end **Create Invoice** flow |

**Flow of `createInvoice`:**

1. **Login** – Open app URL, verify login page, enter username/password and sign in.
2. **Header** – Verify main app and navigate to the page from header data (e.g. Invoices).
3. **Invoices** – Verify Invoices page, then:
   - Select task type from test data (e.g. **Create Invoice**).
   - Verify Create Invoice page.
   - Fill create-invoice form (Business Unit, Supplier, Supplier Site, Number, Amount, Type, Description, Date, Payment Terms, Terms Date) using template + Faker for dynamic fields.
   - Expand invoice lines and set first line (Type, Amount, Distribution Combination ID).
   - Click Save.

**Test data:** Provided via `@DataProvider` in `Test_Invoice` using `HeaderJsonTemplate`, `InvoiceJsonTemplate` (task type, create-invoice payload, invoice line), and `Faker` for numbers and dates.

---

## Dependencies (Summary)

- **TestNG** – Test execution and lifecycle  
- **Selenium** – Browser automation  
- **ExtentReports** – HTML reporting  
- **JavaFaker** – Dynamic test data  
- **Log4j2** – Logging  
- **WebDriverManager** – Driver management  
- Plus: JSON, POI, JDBC, SendGrid, etc. as in `pom.xml`

---

## Author

**Muhammad Ahsan Subhani**
