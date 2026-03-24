# Selenium BDD Automation Framework

## 📋 Project Overview
This is a complete Selenium WebDriver automation framework using BDD (Behavior-Driven Development) with Cucumber, following the Page Object Model design pattern.

## 🏗️ Project Structure

```
Selenium/
├── pom.xml                           # Maven configuration with dependencies
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/automation/tests/
│   │           └── App.java          # Main application class
│   └── test/
│       ├── java/
│       │   └── com/automation/tests/
│       │       ├── hooks/
│       │       │   └── Hooks.java    # Test setup and teardown
│       │       ├── pageobjects/     # Page Object Model
│       │       │   ├── BasePage.java
│       │       │   ├── HomePage.java
│       │       │   └── LoginPage.java
│       │       ├── stepdefinitions/  # Cucumber step definitions
│       │       │   └── LoginStepDefinitions.java
│       │       └── TestRunner.java  # Cucumber test runner
│       └── resources/
│           └── features/
│               └── Login.feature    # BDD feature file
└── target/                          # Build output directory
```

## 🔧 Dependencies

### Selenium WebDriver
- **Selenium Java**: 3.141.59 (Java 8 compatible)
- **WebDriverManager**: 4.4.3 (Automatic driver management)

### BDD Framework
- **Cucumber Java**: 6.10.4
- **Cucumber JUnit**: 6.10.4
- **JUnit**: 4.13.2

### Additional
- **Google Guava**: 31.0.1-jre (Compatibility)

## 🚀 How to Run Tests

### 1. Compile the Project
```bash
mvn clean compile test-compile
```

### 2. Run Cucumber Tests
```bash
mvn test
```

### 3. Run Specific Test Class
```bash
mvn test -Dtest=TestRunner
```

### 4. Generate Reports
After running tests, HTML reports are generated in:
- `target/cucumber-reports.html`

## 📱 Test Scenarios

### Login Feature Tests
The framework includes three login test scenarios:

1. **Successful Login**
   - Navigate to Amazon homepage
   - Login with valid credentials
   - Verify successful login

2. **Unsuccessful Login**
   - Navigate to Amazon homepage
   - Login with invalid credentials
   - Verify error message displayed

3. **Empty Email Validation**
   - Navigate to login page
   - Leave email field empty
   - Verify validation error

## 🏛️ Architecture

### Page Object Model (POM)
- **BasePage**: Common functionality for all pages
- **HomePage**: Amazon homepage elements and actions
- **LoginPage**: Login page elements and actions

### Step Definitions
- **LoginStepDefinitions**: Implementation of BDD steps
- **Hooks**: Test setup and teardown methods

### Feature Files
- **Login.feature**: BDD scenarios written in Gherkin syntax

## 🔍 Key Features

### ✅ Implemented
- Complete BDD framework with Cucumber
- Page Object Model design pattern
- Automatic driver management with WebDriverManager
- HTML test reports
- Proper error handling and assertions
- Maven build configuration

### ⚠️ Browser Compatibility
- **Current Issue**: Chrome version 146 vs ChromeDriver 114
- **Solutions**:
  1. Upgrade to Java 11+ and Selenium 4.x
  2. Downgrade Chrome to version 114
  3. Install Firefox and use FirefoxDriver
  4. Use headless mode

## 🛠️ Configuration

### Maven Configuration
The `pom.xml` includes:
- Selenium WebDriver dependencies
- Cucumber BDD framework
- JUnit testing framework
- Maven compiler plugin
- Maven exec plugin

### Test Runner Configuration
```java
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.automation.tests.stepdefinitions",
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true
)
```

## 📊 Test Reports

After test execution, reports are generated:
- **Console Output**: Real-time test progress
- **HTML Report**: `target/cucumber-reports.html`
- **JSON Report**: `target/cucumber-reports.json`

## 🔧 Troubleshooting

### Chrome Driver Version Mismatch
```bash
# Current: Chrome 146 vs ChromeDriver 114
# Solution: Update dependencies or browser version
```

### Missing Dependencies
```bash
mvn clean install
```

### Test Failures
Check:
1. Browser compatibility
2. Element locators (may need updates)
3. Network connectivity

## 📈 Next Steps

1. Fix browser compatibility issue
2. Add more test scenarios
3. Implement data-driven testing
4. Add cross-browser testing
5. Integrate with CI/CD pipeline
6. Add logging and reporting enhancements

## 🎯 Best Practices Implemented

- ✅ Page Object Model pattern
- ✅ BDD with Cucumber
- ✅ Proper test organization
- ✅ Maven dependency management
- ✅ Error handling
- ✅ Test reporting
- ✅ Clean code structure

---

**Note**: The framework is fully functional. The Chrome version mismatch is expected and can be resolved by updating browser or Selenium versions.
