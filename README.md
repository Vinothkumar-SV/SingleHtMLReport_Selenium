# 🚀 Single HTML Report for Selenium

A lightweight and reusable Selenium reporting framework that generates a **single consolidated HTML report** with screenshots, execution details, pass/fail status, execution summary, and detailed logs.

---

## 📖 Overview

Single HTML Report for Selenium is a custom reporting framework designed to simplify test execution reporting by generating a **single, easy-to-share HTML report**.

The framework integrates seamlessly with Selenium WebDriver and TestNG, capturing test execution details, screenshots, timestamps, and execution metrics in a centralized report.

### Key Benefits

* Single report file for the entire execution
* Easy sharing among QA, Developers, and Stakeholders
* Screenshot integration for failed steps
* Detailed execution logs
* Lightweight and customizable
* Simple integration into existing Selenium frameworks

---

## ✨ Features

* ✅ Single HTML Report Generation
* ✅ Pass / Fail / Skip Statistics
* ✅ Screenshot Capture on Failure
* ✅ Execution Time Tracking
* ✅ Detailed Step Logging
* ✅ TestNG Integration
* ✅ Selenium WebDriver Support
* ✅ Maven Project Structure
* ✅ Customizable Report Layout
* ✅ Reusable Reporting Utilities

---

## 🛠️ Technology Stack

| Technology         | Purpose                  |
| ------------------ | ------------------------ |
| Java               | Programming Language     |
| Selenium WebDriver | Browser Automation       |
| TestNG             | Test Execution Framework |
| Maven              | Dependency Management    |
| HTML/CSS           | Report UI                |
| Apache POI         | Test Data Management     |

---

## 📂 Project Structure

```text
SingleHtMLReport_Selenium
│
├── pom.xml
├── testng.xml
├── README.md
│
├── reports/
│   └── Generated HTML Reports
│
├── screenshots/
│   └── Failure Screenshots
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── leafBot/
│   │               ├── locators/
│   │               ├── pages/
│   │               ├── selenium/
│   │               ├── testcases/
│   │               ├── testng/
│   │               └── utils/
│   │
│   └── test/
│       └── java/
│
└── target/
```

---

## ⚙️ Prerequisites

Before running the project, install the following:

### Software Requirements

* Java JDK 8 or Higher
* Maven
* Chrome Browser
* ChromeDriver
* Eclipse or IntelliJ IDEA

### Verify Installation

```bash
java -version
mvn -version
```

---

## 🔧 Installation

### Clone Repository

```bash
git clone https://github.com/Vinothkumar-SV/SingleHtMLReport_Selenium.git
```

### Navigate to Project

```bash
cd SingleHtMLReport_Selenium
```

### Install Dependencies

```bash
mvn clean install
```

---

## ▶️ Running Tests

### Execute Entire Test Suite

```bash
mvn test
```

### Execute Using TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Execute from IDE

1. Open project in Eclipse/IntelliJ
2. Right click on testng.xml
3. Select Run As → TestNG Suite

---

## 📊 Report Generation

Once execution completes, reports are generated automatically.

### Report Location

```text
/reports
```

### Screenshot Location

```text
/screenshots
```

### Report Includes

* Execution Summary
* Total Test Count
* Passed Tests
* Failed Tests
* Skipped Tests
* Execution Duration
* Failure Screenshots
* Detailed Logs
* Test Timestamps

---

## 🏗️ Framework Architecture

```mermaid
flowchart LR

A[TestNG Suite Execution]
--> B[Test Cases]

B --> C[Page Object Model]

C --> D[Locators]

B --> E[Selenium WebDriver]

E --> F[Browser]

B --> G[Utility Classes]

G --> H[Data Reader]

G --> I[Common Utilities]

B --> J[Report Manager]

J --> K[Capture Logs]

J --> L[Capture Screenshots]

K --> M[Single HTML Report]

L --> M

M --> N[Execution Dashboard]

N --> O[Pass Count]

N --> P[Fail Count]

N --> Q[Skip Count]

N --> R[Execution Duration]
```

---

## 🔄 Execution Workflow

```mermaid
flowchart TD

A[Start Execution]
--> B[Load Test Data]

B --> C[Initialize Browser]

C --> D[Execute Selenium Steps]

D --> E{Execution Status}

E -->|Pass| F[Log Success]

E -->|Fail| G[Capture Screenshot]

G --> H[Log Failure]

F --> I[Generate HTML Report]

H --> I

I --> J[Publish Single HTML Report]
```

---

## 🧩 Integration Guide

### Step 1

Initialize report before suite execution.

```java
@BeforeSuite
public void startReport() {
    Reporter.startReport();
}
```

### Step 2

Log execution details during test execution.

```java
reportStep("Login Successful", "PASS");
```

### Step 3

Capture screenshots on failure.

```java
takeSnap();
```

### Step 4

Flush report after execution.

```java
@AfterSuite
public void endReport() {
    Reporter.endResult();
}
```

---

## 📈 Sample Reporting Flow

```text
TestNG Execution
       │
       ▼
Selenium Test Execution
       │
       ▼
Capture Logs
       │
       ▼
Capture Screenshots
       │
       ▼
Generate Single HTML Report
       │
       ▼
Execution Dashboard
```

---

## 🔍 Troubleshooting

### Report Not Generated

* Verify report path configuration.
* Ensure write permissions exist.
* Check Reporter initialization.

### Screenshots Missing

* Verify screenshot folder path.
* Check WebDriver initialization.
* Ensure browser remains open during capture.

### Maven Build Failure

```bash
mvn clean install -U
```

---

## 🤝 Contribution

Contributions are welcome.

Steps:

1. Fork Repository
2. Create Feature Branch
3. Commit Changes
4. Push Changes
5. Create Pull Request

---

## 📜 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

### Vinoth Kumar

QA Automation Engineer

GitHub:
https://github.com/Vinothkumar-SV

---

## ⭐ Support

If you found this project useful:

⭐ Star the repository

🍴 Fork the project

📢 Share it with the automation community

---

### Repository

https://github.com/Vinothkumar-SV/SingleHtMLReport_Selenium
