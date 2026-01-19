# SauceDemo Automated Tests (TestNG + Selenium)

## Test System
https://www.saucedemo.com

## Tech
- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- Log4j2 (logs -> logs/test.log)
- ExtentReports (HTML report -> reports/extent-report.html)
- WebDriverManager

## Test Cases
- Valid login with correct credentials
- Invalid login with incorrect password
- Full checkout flow (add to cart → checkout → order completion)

## Framework Features
- Test lifecycle management using TestNG (@Before / @After)
- Page Object Model (POM)
- Logging of test steps and errors
- HTML execution report
- Automatic screenshots on test failure

## How to run
1) Install Java 17 and Maven  
2) Clone the project repository  
3) Navigate to project root directory  
4) Run:


## Outputs
- Logs: `logs/test.log`
- HTML report: `reports/extent-report.html`
- Screenshots on failure: `screenshots/`

## Test Credentials
Username: standard_user
Password: secret_sauce


## Notes
- Screenshots are generated automatically only when a test fails
- HTML report contains execution summary, steps, and failure details
- All tests are fully automated and repeatable
