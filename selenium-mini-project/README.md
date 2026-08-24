# Selenium Mini Automation Project

A small Java + Selenium + TestNG project that automates the login flow on
[saucedemo.com](https://www.saucedemo.com/) — a demo site built for practicing
test automation.

## What it covers
- Page Object Model (POM) design
- 3 test scenarios: valid login, invalid password, locked-out user
- WebDriverManager (no manual chromedriver download needed)
- TestNG assertions and test suite configuration

## Tech stack
- Java 11
- Selenium WebDriver 4.23
- TestNG 7.10
- Maven
- WebDriverManager (Bonigarcia)

## Project structure
```
selenium-mini-project/
├── pom.xml
├── testng.xml
├── src/
│   ├── main/java/pages/
│   │   ├── LoginPage.java
│   │   └── ProductsPage.java
│   └── test/java/tests/
│       └── LoginTest.java
```

## How to run
1. Make sure Java 11+ and Maven are installed.
2. Make sure Google Chrome is installed (WebDriverManager auto-downloads the
   matching driver).
3. From the project root, run:
   ```
   mvn test
   ```

## Author
Vachanaa Matti — [GitHub](https://github.com/vachanamatti) | [LinkedIn](https://linkedin.com/in/vachanaa-matti)
