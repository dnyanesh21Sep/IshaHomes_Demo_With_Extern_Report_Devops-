# 🏡 Isha Homes Automation Testing Framework

> A Selenium Automation Testing Framework developed during my **Cognizant Quality Engineering & Assurance (QEA) Internship**. This project automates the testing of the **Isha Homes** website using Java, Selenium WebDriver, TestNG, Page Object Model (POM), and Extent Reports.

---

## 📌 Project Overview

This project demonstrates a complete Selenium Automation Testing Framework following industry best practices.

The framework validates different functionalities of the **Isha Homes** website, including:

- ✅ Landing Page Validation
- ✅ Live Chat Popup Handling
- ✅ Navigation Testing
- ✅ URL Validation
- ✅ Completed Projects Verification
- ✅ Project Count Validation
- ✅ Scroll Verification
- ✅ Contact Us Page Validation
- ✅ Email Verification
- ✅ Screenshot Capture
- ✅ HTML Report Generation using Extent Reports

---

# 🚀 Technologies Used

| Technology | Purpose |
|------------|----------|
| Java | Programming Language |
| Selenium WebDriver | Browser Automation |
| TestNG | Test Execution Framework |
| Maven | Dependency Management |
| Page Object Model (POM) | Framework Design Pattern |
| Extent Reports | HTML Reporting |
| Apache Commons IO | Screenshot File Handling |
| Git & GitHub | Version Control |

---

# 📂 Project Structure

```
IshaHomes_Demo_With_Extern_Report_Devops
│
├── reports
│   ├── ExtentReport.html
│   └── screenshots
│
├── src
│   ├── main
│   │    ├── pages
│   │    └── utils
│   │
│   └── test
│        └── java
│             └── tests
│                  └── IshaHomeTest.java
│
├── pom.xml
└── README.md
```

---

# ⚙️ Framework Features

## ✅ Page Object Model (POM)

The framework follows the **Page Object Model** design pattern which separates page elements from test scripts.

Benefits:

- Easy Maintenance
- Code Reusability
- Better Readability
- Less Code Duplication

---

## ✅ Selenium WebDriver

Used for

- Browser Launch
- Element Identification
- Navigation
- Click Actions
- Scrolling
- URL Validation

---

## ✅ TestNG

Implemented using

- @BeforeClass
- @Test
- dependsOnMethods
- @AfterClass
- Assertions

Benefits

- Test Dependency
- Test Execution Control
- Reporting
- Parallel Execution Support

---

## ✅ Extent Reports

Generates professional HTML reports after execution.

Features

- Pass/Fail Status
- Screenshot Attachment
- Execution Logs
- Easy Debugging
- Professional Dashboard

Output

```
reports/
     ExtentReport.html
```

---

## ✅ Screenshot Capture

Automatic screenshots are captured during execution.

Location

```
reports/screenshots/
```

Screenshots are attached directly to the Extent Report.

---

# 🧪 Automated Test Scenarios

### ✔ Landing Page Verification

- Launch Website
- Handle Live Chat Popup
- Validate Page Load
- Capture Screenshot

---

### ✔ Completed Projects

- Navigate to Completed Projects
- Validate URL
- Capture Screenshot

---

### ✔ Project Count Validation

- Count Total Completed Projects
- Verify Expected Count

---

### ✔ Scroll Validation

- Scroll Down Page
- Validate Execution

---

### ✔ Contact Us Page

- Navigate to Contact Us
- Verify URL
- Capture Screenshot

---

### ✔ Email Validation

Validate Marketing Email

Expected

```
marketing@ishahomes.com
```

---

# 📊 Test Execution Flow

```
Launch Browser
      │
      ▼
Landing Page
      │
      ▼
Completed Projects
      │
      ▼
Count Projects
      │
      ▼
Scroll Down
      │
      ▼
Contact Us
      │
      ▼
Verify Email
      │
      ▼
Generate Report
      │
      ▼
Close Browser
```

---

# ▶️ How to Run

## Clone Repository

```bash
git clone https://github.com/dnyanesh21Sep/IshaHomes_Demo_With_Extern_Report_Devops.git
```

---

## Open Project

Open the project using

- IntelliJ IDEA
- Eclipse

---

## Install Dependencies

```bash
mvn clean install
```

---

## Execute Tests

```bash
mvn test
```

or execute

```
testng.xml
```

---

# 📷 Reporting

After successful execution

Open

```
reports/ExtentReport.html
```

Example Features

- ✔ Passed Tests
- ✔ Failed Tests
- ✔ Execution Time
- ✔ Screenshots
- ✔ Logs

---

# 🎯 Skills Demonstrated

- Selenium WebDriver
- Java
- TestNG
- Page Object Model
- Automation Framework Design
- Extent Reports
- Screenshot Handling
- Assertions
- Maven
- Git
- GitHub
- Browser Automation
- Functional Testing
- UI Testing

---

# 💡 Learning Outcome

Through this project, I gained practical experience in

- Designing a Selenium Automation Framework
- Implementing Page Object Model
- Writing reusable automation scripts
- Capturing screenshots automatically
- Generating professional HTML reports
- TestNG Assertions
- Dependency-based Test Execution
- Browser Automation Best Practices

---

# 👨‍💻 Developed By

**Dnyanesh Baburao More**

📍 Pune, Maharashtra

📧 dnyaneshmore73@gmail.com

🔗 LinkedIn

https://www.linkedin.com/in/dnyanesh-more-7273212b7

💻 GitHub

https://github.com/dnyanesh21Sep

---

# ⭐ If you found this project helpful, don't forget to Star ⭐ the repository!
