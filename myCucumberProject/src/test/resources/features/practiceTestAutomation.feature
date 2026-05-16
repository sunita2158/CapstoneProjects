Feature: Validate test automation Login feature

#Scenario: Validate the test Automation Login
#Given The user launch application URL "https://practicetestautomation.com/practice-test-login/"
#When The user enter the User name "student"
#When The user enter the Password "Password123"
#When The user submit login page
#Then The user validates the login Successfully 

Scenario Outline: Validate the test Automation Login
Given The user launch application URL "<URL>"
When The user enter the User name "<username>"
When The user enter the Password "<password>"
When The user submit login page
Then The user validates the login Successfully 

Examples:
| username | password |URL | 
|student | Password123 | https://practicetestautomation.com/practice-test-login/| 
|student | Password123 | https://practicetestautomation.com/practice-test-login/| 
|student | Password123 | https://practicetestautomation.com/practice-test-login/| 
|student | Password123 | https://practicetestautomation.com/practice-test-login/| 