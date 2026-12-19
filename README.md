# Selenium TestNG Automation Testing

Automated tests built with **Selenium WebDriver**, **Java**, **TestNG** and **Maven**.

Tests run on the practice site: https://the-internet.herokuapp.com

## Tests Covered

| Test Class | What it covers |
|------------|----------------|
| TextAndButtonTest | Text input and button actions |
| CheckboxTest | Checkbox select and unselect |
| KeysTest | Keyboard actions using `Keys` |
| NavigationTest | `navigate().to()`, `back()`, `forward()`, `refresh()` |
| ManageTest | Window and cookie management using `manage()` |
| WindowsTest | Multiple window and tab handling |

`BaseTest` contains the common setup and teardown (browser start, maximize, implicit wait, quit).

## Tech Stack

- Java 17
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Maven
- Google Chrome (driver is managed automatically by Selenium Manager)

## Project Structure

```
├── pom.xml
├── testng.xml
└── src/test/java/com/demo/testing/
    ├── BaseTest.java
    ├── TextAndButtonTest.java
    ├── CheckboxTest.java
    ├── KeysTest.java
    ├── NavigationTest.java
    ├── ManageTest.java
    └── WindowsTest.java
```

## How to Run

**Eclipse:** Right-click `testng.xml` > Run As > TestNG Suite

**Command line:**

```bash
git clone https://github.com/kundandeveloper22/web-form-automation-testing.git
cd web-form-automation-testing
mvn clean test
```

## Reports

After running, open `target/surefire-reports/index.html`.

## Author

Kundan Mishra
