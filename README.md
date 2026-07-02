# Selenium Practice — Test Automation with Java, TestNG & Page Object Model

A Selenium WebDriver automation project built while learning test automation from
scratch. Demonstrates core automation testing skills using Java, Maven, Selenium
WebDriver, and TestNG, structured with the industry-standard **Page Object Model
(POM)** design pattern.

Tests run against [demoqa.com](https://demoqa.com), a public site made for
Selenium practice.

## Tech Stack

- **Java** — programming language
- **Selenium WebDriver 4** — browser automation
- **TestNG** — test framework (assertions, annotations, data-driven testing)
- **Maven** — dependency and build management
- **WebDriverManager** — automatic browser driver management

## Project Structure

```
selenium-practice/
├── pom.xml
├── src/main/java/org/example/
│   ├── TextBoxPage.java              # Page Object for the Text Box form
│   └── DynamicPropertiesPage.java    # Page Object for dynamic/delayed elements
└── src/test/java/org/example/
    └── TextBoxTest.java              # Test cases
```

## What's covered

| Test | Type | What it verifies |
|---|---|---|
| `verifyTextBoxFormSubmission` | Positive | Full form fill + submit returns correct data |
| `verifyInvalidEmailShowsErrorStyling` | Negative | Invalid email input triggers correct validation styling |
| `verifyFormWithMultipleNames` | Data-driven | Same form logic run automatically across 3 different names via `@DataProvider` |
| `verifyElementBecomesVisibleAfterDelay` | Explicit wait | Element that appears after a delay is correctly waited for using `WebDriverWait` |

## Key concepts demonstrated

- **Page Object Model** — locators and page actions are separated from test logic,
  so tests read like plain English and locators only need updating in one place
- **Explicit waits** (`WebDriverWait` + `ExpectedConditions`) — avoids flaky,
  timing-dependent test failures
- **TestNG assertions** — `Assert.assertEquals`, `Assert.assertTrue` for real
  pass/fail verification, not just console output
- **Data-driven testing** — one test method, multiple input sets, via
  `@DataProvider`
- Handling a real-world **click-interception issue** (ad overlay blocking a
  button) using `JavascriptExecutor`

## How to run

1. Install Java JDK 11+ and Maven (or open in IntelliJ IDEA, which bundles Maven)
2. Clone this repo:
   ```
   git clone https://github.com/Ravi-hello-99/selenium-practice.git
   ```
3. Open in IntelliJ IDEA, let Maven download dependencies
4. Right-click `TextBoxTest.java` → **Run 'TextBoxTest'**

Chrome will open automatically, run all test cases, and TestNG will report a
pass/fail summary in the console.

## About

Built as part of hands-on learning in Selenium test automation, alongside prior
experience in data analysis (SQL, Power BI, Excel). See my other projects on my
[GitHub profile](https://github.com/Ravi-hello-99).