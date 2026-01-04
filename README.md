# Playwright Java Automation Framework

A production-ready, enterprise-level Web Automation Framework using Playwright with Java, TestNG, and Allure Reporting.

## 🚀 Features

- **Playwright Java** - Modern, fast, and reliable browser automation
- **Page Object Model (POM)** - Industry-standard design pattern
- **TestNG** - Powerful testing framework with parallel execution
- **Allure Reporting** - Beautiful and comprehensive test reports
- **Responsive Testing** - Cross-device testing (Desktop, Tablet, Mobile)
- **CI/CD Integration** - GitHub Actions pipeline ready
- **Log4j2 Logging** - Comprehensive logging system
- **Thread-Safe Execution** - Parallel test execution support
- **Retry Mechanism** - Automatic retry for flaky tests
- **Screenshot & Video Capture** - On test failure

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

## 🏗️ Framework Structure

```
playwright/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/automation/
│   │   │       ├── base/              # Base classes (BaseTest, BasePage, PlaywrightFactory)
│   │   │       ├── config/            # Configuration management
│   │   │       ├── constants/         # Test constants
│   │   │       ├── listeners/         # TestNG listeners
│   │   │       ├── pages/             # Page Object classes
│   │   │       └── utils/             # Utility classes
│   │   └── resources/
│   │       ├── config.properties      # Configuration file
│   │       └── log4j2.xml            # Logging configuration
│   └── test/
│       ├── java/
│       │   └── com/automation/
│       │       └── tests/             # Test classes
│       └── resources/
│           └── test-data/             # Test data files
├── .github/
│   └── workflows/
│       └── playwright.yml            # CI/CD pipeline
├── testng.xml                        # TestNG suite configuration
└── pom.xml                           # Maven dependencies
```

## ⚙️ Configuration

Edit `src/main/resources/config.properties` to configure:

```properties
# Environment
environment=qa
base.url=https://the-internet.herokuapp.com

# Browser
browser=chromium
headless=false
timeout=30000

# Screenshot & Video
screenshot.on.failure=true
video.on.failure=true
```

## 🧪 Running Tests

### Run all tests
```bash
mvn clean test
```

### Run specific test suite
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Run tests by group
```bash
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression
mvn clean test -Dgroups=responsive
```

### Run tests in parallel
```bash
mvn clean test -Dparallel=methods -DthreadCount=3
```

### Generate Allure Report
```bash
mvn allure:serve
```

## 📱 Responsive Testing

The framework supports responsive testing across multiple devices:

- **Desktop**: 1920x1080, 1366x768, 2560x1440
- **Tablet**: iPad Pro, iPad Air, iPad Mini
- **Mobile**: iPhone 14, Pixel 7, Samsung Galaxy S21

Example:
```java
@Test
@Parameters({"device"})
public void testResponsive(@Optional("iPhone 14") String device) {
    // Test code
}
```

## 🎯 Test Tags

- `smoke` - Critical smoke tests
- `regression` - Full regression suite
- `responsive` - Responsive design tests
- `sanity` - Sanity check tests

## 📊 Reporting

### Allure Reports
- Generate: `mvn allure:serve`
- View: Opens in browser automatically
- CI/CD: Reports uploaded as artifacts

### Logs
- Location: `target/logs/automation.log`
- Rolling: Daily rotation with size limit

## 🔄 CI/CD Pipeline

The GitHub Actions workflow:
- Runs on push/PR to main/develop
- Executes tests in parallel (3 shards)
- Generates and uploads Allure reports
- Captures screenshots/videos on failure
- Publishes reports to GitHub Pages

## 🛠️ Best Practices

1. **Page Object Model**: All page interactions in Page classes
2. **Base Classes**: Extend BaseTest and BasePage
3. **Thread Safety**: Use ThreadLocal in PlaywrightFactory
4. **Wait Strategies**: Use explicit waits, avoid Thread.sleep()
5. **Test Data**: Store in constants or JSON files
6. **Logging**: Use Log4j2 for all logging
7. **Assertions**: Use TestNG assertions with descriptive messages

## 📝 Example Test

```java
@Test(groups = {"smoke"})
public void testLogin() {
    LoginPage loginPage = new LoginPage(getPage());
    loginPage.navigateToLoginPage();
    loginPage.login("username", "password");
    Assert.assertTrue(loginPage.isLoginSuccessful());
}
```

## 🐛 Troubleshooting

### Browser not found
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### Tests failing in CI
- Check headless mode: `headless=true` in config
- Verify browser installation in CI
- Check timeout values

## 📚 Documentation

- [Playwright Java Docs](https://playwright.dev/java/)
- [TestNG Documentation](https://testng.org/doc/)
- [Allure Framework](https://docs.qameta.io/allure/)

## 🤝 Contributing

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## 📄 License

This project is licensed under the MIT License.

---

**Built with ❤️ for Quality Assurance**

