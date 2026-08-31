# Argenx Selenium Automation Framework

This project is a **Selenium-based automation framework** designed for robust, scalable, and maintainable test execution. It supports multiple browsers, dynamic test configuration, and integration with tools **BrowserStack**.

---

## Features
- **Multi-Browser Support**: Chrome, Firefox, Edge, and Safari for both local and remote execution.
- **Dynamic Test Execution**: Control test execution via a CSV configuration file.
- **Parallel Execution**: Leverage TestNG for parallel test execution.
- **BrowserStack Integration**: Execute tests on a cloud-based Selenium Grid.
- **Custom Reports**: Generate detailed execution reports.
- **Per-Test Browser Configuration**: Run individual tests on specific browsers (Chrome, Edge, Firefox, Safari) as defined in the CSV file.

---

## Prerequisites
1. **Java**: Version 18 or above.
2. **Maven**: For dependency management and test execution.
3. **Browsers**: Latest versions of Chrome, Firefox, Edge, and Safari.
4. **WebDriverManager**: Automatically handles browser driver binaries.

---

## Folder Structure
```
src/
├── main/
│   ├── java/
│   │   ├── com/argenx/WebAutomation/base/        # Core framework classes
│   │   ├── com/argenx/WebAutomation/seleniumUtils/ # Selenium utilities
│   │   └── com/argenx/WebAutomation/utillib/     # Utility classes
│
│      
├── test/
│   ├── java/
│   │   └── com/argenx/WebAutomation/tests/       # Test classes
resources/
├── testng.xml                                    # TestNG configuration
├── TestExecutionFlags.csv                        # Test execution flags
pom.xml                                           # Maven configuration
README.md                                         # Project documentation
```

---

## Test Configuration
### Command-Line Arguments
- `-Dbrowser`: Specify the browser for execution (`chrome`, `firefox`, `edge`, `safari`).
- `-DEnvironment`: Target environment (e.g., `prod`, `staging`).
- `-DtestingType`: Type of tests to execute (`sanity`, `regression`).
- `-DEmailSend`: Enable/disable email reporting (`yes`/`no`).
- `-DisBrowserStack`: Use BrowserStack for execution (`true`/`false`).
- `-DhealeniumActive`: Enable Healenium self-healing (`true`/`false`).
- `-DgridBrowser`: Specify browser for remote grid execution.
- `-DPlatform`: Platform for execution (e.g., `"Windows 10"`, `"macOS Ventura"`).
- `-DBrowserVersion`: Browser version (e.g., `121`).

---

## Running Tests

### Basic Maven Command
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml -Dbrowser=chrome -DEnvironment=prod -DtestingType=sanity -DEmailSend=no -DisBrowserStack=false -DhealeniumActive=false -DgridBrowser=chrome -DPlatform="Windows 10" -DBrowserVersion=121
```

### Example Commands
#### Run Sanity Tests on Chrome
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml -Dbrowser=chrome -DEnvironment=prod -DtestingType=sanity
```

#### Run Regression Tests on Firefox
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml -Dbrowser=firefox -DEnvironment=staging -DtestingType=regression
```

#### Execute Tests on Safari
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml -Dbrowser=safari -DEnvironment=prod
```

#### Execute Tests on BrowserStack
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml -DisBrowserStack=true -Dbrowser=chrome -DEnvironment=prod
```

---

## CSV Configuration File
**File Name**: `TestExecutionFlags.csv`

### Sample Content
```csv
Test Case Name,Enabled (T/F),Run on Chrome,Run on Edge,Run on FireFox,Run on Safari,Number of Threads
validateBrokenImages1,T,T,F,F,F,5

```
- **Test Case Name**: Name of the test method.
- **Enabled (T/F)**: `T` for enabled, `F` for disabled.
- **Run on Chrome/Edge/FireFox/Safari**: `T` to execute on that browser, `F` otherwise.
- **Number ofThread**: Number of threads for parallel execution.

### New Feature: Per-Test Browser Execution
Each test can be configured to run on specific browsers as defined in the CSV file. For example:
- If `Run on Chrome = T` and `Run on Edge = T`, the test will execute on both Chrome and Edge.
- If all browser flags are `F`, the test defaults to run on Chrome.

---

## Browser Support
- **Chrome**: Fully supported with the latest Selenium and WebDriverManager.
- **Firefox**: Configured with `FirefoxOptions` for local and remote execution.
- **Edge**: Configured with `EdgeOptions` for local and remote execution.
- **Safari**: Configured with `SafariOptions` for local execution on macOS.

---

## Reporting
- Detailed execution reports are generated after each run.
- Integrate with email reporting by setting `-DEmailSend=yes`.

---

## Author
- **Name**: Akhilesh Kumar

