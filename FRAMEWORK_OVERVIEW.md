# Framework Overview

## 📁 Complete Project Structure

```
playwright/
├── .github/
│   └── workflows/
│       └── playwright.yml              # CI/CD Pipeline
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/automation/
│   │   │       ├── base/
│   │   │       │   ├── BasePage.java          # Base page class with common methods
│   │   │       │   ├── BaseTest.java          # Base test class with setup/teardown
│   │   │       │   └── PlaywrightFactory.java # Browser factory (ThreadLocal)
│   │   │       ├── config/
│   │   │       │   └── ConfigReader.java      # Configuration management
│   │   │       ├── constants/
│   │   │       │   └── TestConstants.java     # Test constants
│   │   │       ├── listeners/
│   │   │       │   ├── RetryAnalyzer.java     # Retry failed tests
│   │   │       │   └── TestListener.java      # Test execution listener
│   │   │       ├── pages/
│   │   │       │   └── LoginPage.java         # Sample Page Object
│   │   │       └── utils/
│   │   │           ├── DeviceConfig.java      # Device emulation config
│   │   │           ├── JSONUtils.java         # JSON operations
│   │   │           └── ScreenshotUtils.java   # Screenshot utilities
│   │   └── resources/
│   │       ├── config.properties             # Framework configuration
│   │       └── log4j2.xml                    # Logging configuration
│   └── test/
│       ├── java/
│       │   └── com/automation/
│       │       └── tests/
│       │           ├── LoginTest.java          # Sample login tests
│       │           └── ResponsiveTest.java     # Responsive testing examples
│       └── resources/
│           ├── allure.properties              # Allure configuration
│           └── test-data/
│               └── sample-test-data.json       # Sample test data
├── .gitignore                                 # Git ignore rules
├── pom.xml                                    # Maven dependencies
├── testng.xml                                 # TestNG suite configuration
├── README.md                                  # Main documentation
├── QUICK_START.md                             # Quick start guide
└── FRAMEWORK_OVERVIEW.md                      # This file
```

## 🏗️ Architecture Components

### 1. Base Classes

#### `BaseTest`
- Test setup and teardown
- Screenshot capture on failure
- Allure attachment
- Browser cleanup

#### `BasePage`
- Common page operations
- Element interactions
- Waits and assertions
- Screenshot capabilities

#### `PlaywrightFactory`
- Thread-safe browser initialization
- Device emulation support
- Browser context management
- ThreadLocal for parallel execution

### 2. Configuration Management

#### `ConfigReader`
- Properties file reading
- Type-safe getters
- Default values support
- Environment-based config

### 3. Utilities

#### `DeviceConfig`
- Device emulation configurations
- Mobile/Tablet/Desktop detection
- Viewport management

#### `ScreenshotUtils`
- Automatic screenshot capture
- Organized by device/test
- Timestamp-based naming

#### `JSONUtils`
- JSON file reading
- Object serialization/deserialization
- Test data management

### 4. Test Infrastructure

#### `RetryAnalyzer`
- Automatic test retry
- Configurable retry count
- Flaky test handling

#### `TestListener`
- Test execution monitoring
- Logging and reporting
- Lifecycle management

## 🎯 Design Patterns

1. **Page Object Model (POM)**
   - Separation of page logic and tests
   - Reusable page methods
   - Maintainable locators

2. **Factory Pattern**
   - PlaywrightFactory for browser creation
   - Centralized browser management

3. **Singleton Pattern**
   - ConfigReader for configuration
   - Single source of truth

4. **ThreadLocal Pattern**
   - Thread-safe parallel execution
   - Isolated browser instances

## 📱 Responsive Testing

### Supported Devices

**Mobile:**
- iPhone 14 / 14 Pro / 13 / 12
- Pixel 7 / 5
- Samsung Galaxy S21

**Tablet:**
- iPad Pro / Air / Mini

**Desktop:**
- Desktop (1920x1080)
- Laptop (1366x768)
- Desktop Large (2560x1440)

### Usage
```java
@Test
@Parameters({"device"})
public void test(@Optional("iPhone 14") String device) {
    Page page = getPageWithDevice(device);
    // Test code
}
```

## 🔄 CI/CD Integration

### GitHub Actions Features
- Parallel test execution (3 shards)
- Allure report generation
- Artifact uploads
- Screenshot/video capture on failure
- Report publishing to GitHub Pages

### Pipeline Steps
1. Checkout code
2. Setup JDK 17
3. Install Playwright browsers
4. Run tests in parallel
5. Generate Allure reports
6. Upload artifacts
7. Publish reports

## 📊 Reporting

### Allure Reports
- Test execution history
- Screenshots and videos
- Step-by-step logs
- Grouped by features/epics
- Severity levels

### Logs
- Console output
- File logging (target/logs/)
- Rolling file appender
- Log levels (DEBUG, INFO, WARN, ERROR)

## 🧪 Test Execution

### Test Groups
- `smoke` - Critical tests
- `regression` - Full suite
- `responsive` - Cross-device tests
- `sanity` - Quick validation

### Execution Modes
- Sequential (default)
- Parallel (methods/classes)
- Data-driven (DataProvider)
- Parameterized (@Parameters)

## 🔧 Configuration

### Key Settings (config.properties)
```properties
base.url=https://the-internet.herokuapp.com
browser=chromium
headless=false
timeout=30000
retry.count=2
thread.count=3
```

### Environment Support
- QA
- UAT
- PROD
- Custom environments

## ✅ Best Practices Implemented

1. ✅ No hardcoded values
2. ✅ Explicit waits (no Thread.sleep)
3. ✅ Proper exception handling
4. ✅ Comprehensive logging
5. ✅ Thread-safe execution
6. ✅ Clean code principles
7. ✅ DRY (Don't Repeat Yourself)
8. ✅ SOLID principles
9. ✅ Meaningful naming
10. ✅ Documentation

## 🚀 Ready for Production

This framework is:
- ✅ **Scalable** - Easy to add new tests and pages
- ✅ **Maintainable** - Clean structure and patterns
- ✅ **Reliable** - Retry mechanism and error handling
- ✅ **Fast** - Parallel execution support
- ✅ **Comprehensive** - Full reporting and logging
- ✅ **CI/CD Ready** - GitHub Actions integration
- ✅ **Interview Ready** - Industry-standard patterns

---

**Framework Version:** 1.0.0  
**Last Updated:** 2024  
**Maintained By:** Automation Team

