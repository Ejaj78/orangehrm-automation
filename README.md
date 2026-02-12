# 🧪 OrangeHRM Automation Framework

A Selenium Test Automation Framework built using Java, TestNG, and Page Object Model (POM) to automate core HR functionalities of the OrangeHRM web application.

---

## 🚀 Project Overview

This project automates major employee management features of OrangeHRM, including:

- 🔐 Login Functionality
- ➕ Add Employee
- 🔍 Search Employee
- ✏️ Update Employee Details
- ❌ Delete Employee
- 📸 Screenshot Capture on Failure
- ⚙️ Configurable Test Environment

The framework follows industry best practices such as:
- Page Object Model (POM)
- Explicit Waits
- Reusable Utility Classes
- Config-driven setup
- Clean Test Structure

---

## 🛠 Tech Stack

- **Java**
- **Selenium**
- **TestNG**
- **Maven**
- **WebDriverManager**
- **Page Object Model Design Pattern**

---


## 📂 Project Structure

```
OrangeHRM_Automation/
│
├── src
│   ├── main
│   │   └── java
│   │       ├── base
│   │       │   └── BaseTest.java
│   │       │
│   │       ├── pages
│   │       │   ├── LoginPage.java
│   │       │   ├── DashboardPage.java
│   │       │   │
│   │       │   └── employeepage
│   │       │       ├── AddEmployeePage.java
│   │       │       ├── ViewEmployeePage.java
│   │       │       ├── UpdateEmployeePage.java
│   │       │       └── DeleteEmployeePage.java
│   │       │
│   │       └── utils
│   │           ├── WaitUtils.java
│   │           ├── ConfigReader.java
│   │           └── ScreenshotUtil.java
│   │
│   └── test
│       └── java
│           └── tests
│               ├── LaunchTest.java
│               ├── LoginTest.java
│               │
│               └── employeetest
│                   ├── AddEmployeeTest.java
│                   ├── ViewEmployeeTest.java
│                   ├── UpdateEmployeeTest.java
│                   └── DeleteEmployeeTest.java
│
├── src/test/resources
│   └── config.properties
│
├── screenshots/
│
├── testng.xml
├── pom.xml
└── README.md

```

---

## ⚙️ Configuration

All environment settings are managed inside:

```src/test/resources/config.properties```

Example:
```properties
url=https://opensource-demo.orangehrmlive.com/
browser=chrome
username=Admin
password=admin123
imgtype=.png
```
---


▶️ How to Run the Tests
Using IntelliJ IDEA

1. Clone the repository

2. Open the project as a Maven Project

3. Wait for dependencies to download

4. Run the TestNG test classes 
     OR
5. Right-click on ```testng.xml``` → Run

🔹Using Maven (Command Line)

You can also run the tests using Maven from the terminal:
```
mvn clean test
```

📌 What this command does:

- ```clean``` → Deletes the previous build (target folder)

- ```test``` → Executes all TestNG test cases

This ensures the project runs in a clean environment every time.

---

📸 Screenshot Handling

If a test fails, screenshots are automatically saved in:
```
/screenshots
```

Each screenshot is timestamped for easy tracking.

---

🧠 Framework Highlights

- Custom WaitUtils for synchronization

- ConfigReader for environment flexibility

- Dynamic XPath handling

- Clean separation of Test and Page classes

- Reusable CRUD methods

📌 Future Improvements

- Data-Driven Testing (Excel / JSON)

- CI/CD Integration (GitHub Actions)

- Allure Reporting

- Cross-browser testing

---

👨‍💻 Author

Ejaj Ansari, 
QA Automation Engineer (Selenium | Java | TestNG)
