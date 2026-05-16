# ✈️ Flight Booking Automation (BlazeDemo)

## 📌 Description

This project automates a flight booking workflow on the BlazeDemo
website using Selenium WebDriver and TestNG. It follows a Page Object
Model (POM) design and supports data-driven testing.

------------------------------------------------------------------------

## 🚀 Features

-   Search flights between cities\
-   Select and reserve flights\
-   Fill passenger and payment details\
-   Validate credit card input (empty, numeric check, etc.)\
-   Data-driven testing using TestNG DataProvider\
-   Page Object Model (POM) structure

------------------------------------------------------------------------

## 🛠️ Tech Stack

-   Java\
-   Selenium WebDriver\
-   TestNG\
-   Maven\
-   Jenkins (for CI, optional)

------------------------------------------------------------------------

## 📂 Project Structure

    src
     ├── main
     │    └── java
     │         └── com.blazedemo.pages
     │              ├── HomePage.java
     │              ├── ReservePage.java
     │              ├── PurchasePage.java
     │              └── ConfirmationPage.java
     │
     ├── test
     │    └── java
     │         └── com.blazedemo.test
     │              └── FlightBookingTest.java
     │
     └── utils
          └── Base.java

------------------------------------------------------------------------

## ⚙️ Setup Instructions

1.  Clone the repository:

        git clone <your-repo-url>

2.  Open the project in IDE (Eclipse / IntelliJ)

3.  Install dependencies:

        mvn clean install

4.  Run tests using TestNG:

    -   Right-click `testng.xml` → Run\
        OR\

    ```{=html}
    <!-- -->
    ```
        mvn test

------------------------------------------------------------------------

## ▶️ Test Execution Flow

1.  Open BlazeDemo homepage\
2.  Select departure and destination cities\
3.  Choose a flight\
4.  Enter passenger details\
5.  Validate credit card field\
6.  Complete purchase\
7.  Verify confirmation page

------------------------------------------------------------------------

## ✅ Sample Test Scenarios

-   Verify user can book a flight successfully\
-   Validate credit card field is not empty\
-   Validate credit card contains only numbers\
-   Execute test with multiple datasets (DataProvider)

------------------------------------------------------------------------

## 📊 Data-Driven Testing

-   Uses TestNG `@DataProvider`\
-   Supports multiple rows of test data\
-   Handles last row logic for navigation and validation

------------------------------------------------------------------------

## 🔧 CI/CD (Optional)

-   Integrated with Jenkins\
-   Supports Maven build execution\
-   Can be scheduled or triggered via Git

------------------------------------------------------------------------

## 📸 Screenshots

(Add screenshots of test execution or reports here)

------------------------------------------------------------------------

## 👩‍💻 Author

Sunita H

------------------------------------------------------------------------

## 📌 Notes

-   Ensure browser drivers are configured properly\
-   Update test data as needed in DataProvider\
-   Handle synchronization using waits to avoid exceptions
