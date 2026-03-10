# Parabank Selenium Automation

## Project Description

This project automates the ParaBank web application using Selenium WebDriver with Java and TestNG.
The framework follows the Page Object Model (POM) design pattern for better code organization and maintainability.

Website Tested: https://parabank.parasoft.com

## Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Page Object Model (POM)

## Test Scenario

The automated end-to-end test performs the following steps:

1. Register a new user
2. Login with the registered user
3. Open a second savings account
4. Transfer funds between accounts
5. Logout

## Project Structure

Base

* BaseTest.java

Pages

* LogInPage.java
* RegisterPage.java
* OpenSecondAccountPage.java
* TransferFunds.java

Tests

* ParaBankTest.java

## How to Run the Test

1. Clone the repository
2. Open the project in IntelliJ IDEA or Eclipse
3. Run the TestNG test `ParaBankTest.java`

## Author

Automation testing practice project using Selenium WebDriver.
