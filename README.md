# Web Form Automation Testing

Automated testing of a web form using **Selenium WebDriver**, **Java**, **TestNG** and **Maven**.

The tests run on the Selenium practice page:
https://www.selenium.dev/selenium/web/web-form.html

## Features Tested

| # | Test | What it verifies |
|---|------|------------------|
| 1 | Text | Typing text in the input field with `sendKeys()` and reading its value |
| 2 | Button | Submit button is displayed and enabled |
| 3 | Checkbox | Default checked state of a checkbox |
| 4 | Click | Clicking an unchecked checkbox selects it |
| 5 | Keys | Select all, copy, cut, paste and delete using `Keys` |
| 6 | Navigation | `navigate().to()`, `back()`, `forward()`, `refresh()` |
| 7 | Manage | Maximize window, add, get and delete cookies |
| 8 | Windows | Open a new tab, switch between windows, close and return to the parent window |

## Tech Stack

- Java 17
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Maven
- Google Chrome (ChromeDriver is managed automatically by Selenium Manager)

## Project Structure

```
web-form-automation-testing/
├── .gitignore
├── pom.xml
├── README.md
└── src/test/java/com/testing/
    └── SeleniumTest.java
```

## Prerequisites

- JDK 17 or higher
- Maven 3.6+
- Google Chrome installed
- Eclipse or IntelliJ IDEA (optional)

## How to Run

**Eclipse**

1. File > Import > Existing Maven Projects
2. Right-click on `SeleniumTest.java` > Run As > TestNG Test

**Command line**

```bash
git clone https://github.com/kundandeveloper22/web-form-automation-testing.git
cd web-form-automation-testing
mvn clean test
```

## Reports

After a run, the TestNG report is available at:

- `target/surefire-reports/index.html` (Maven)
- `test-output/index.html` (Eclipse)

## Concepts Used

- Locators: `By.id`, `By.name`, `By.xpath`
- Assertions: `assertTrue`, `assertEquals`, `assertNull`
- TestNG annotations: `@BeforeMethod`, `@Test`, `@AfterMethod`
- Keyboard actions with `Keys.chord()`
- Browser control: `navigate()`, `manage()`, `switchTo()`

## Author

Kundan Mishra
