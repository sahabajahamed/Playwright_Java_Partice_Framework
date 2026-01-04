# Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### 1. Prerequisites Check
```bash
java -version  # Should be Java 17+
mvn -version   # Should be Maven 3.6+
```

### 2. Install Playwright Browsers
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install --with-deps chromium"
```

### 3. Run Your First Test
```bash
# Run all tests
mvn clean test

# Run smoke tests only
mvn clean test -Dgroups=smoke

# Run specific test class
mvn clean test -Dtest=LoginTest
```

### 4. View Allure Report
```bash
mvn allure:serve
```

## 📝 Writing Your First Test

### Step 1: Create a Page Class
```java
package com.automation.pages;

import com.automation.base.BasePage;
import com.microsoft.playwright.Page;

public class HomePage extends BasePage {
    private static final String HEADER = "h1";
    
    public HomePage(Page page) {
        super(page);
    }
    
    public String getHeaderText() {
        return getTextWithWait(HEADER);
    }
}
```

### Step 2: Create a Test Class
```java
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    
    @Test(groups = {"smoke"})
    public void testHomePage() {
        HomePage homePage = new HomePage(getPage());
        homePage.navigateTo("/");
        Assert.assertNotNull(homePage.getHeaderText());
    }
}
```

## 🔧 Common Commands

### Test Execution
```bash
# Run all tests
mvn clean test

# Run with specific browser
mvn clean test -Dbrowser=firefox

# Run in headless mode
mvn clean test -Dheadless=true

# Run with parallel execution
mvn clean test -Dparallel=methods -DthreadCount=5
```

### Reporting
```bash
# Generate and serve Allure report
mvn allure:serve

# Generate report only
mvn allure:report
```

### Debugging
```bash
# Run with debug logging
mvn clean test -X

# Run single test method
mvn clean test -Dtest=LoginTest#testSuccessfulLogin
```

## 📱 Responsive Testing

### Using Device Emulation
```java
@Test
@Parameters({"device"})
public void testResponsive(@Optional("iPhone 14") String device) {
    Page page = getPageWithDevice(device);
    // Your test code
}
```

### Available Devices
- **Mobile**: iPhone 14, Pixel 7, Samsung Galaxy S21
- **Tablet**: iPad Pro, iPad Air, iPad Mini
- **Desktop**: desktop, laptop, desktop-large

## 🎯 Test Groups

```java
@Test(groups = {"smoke", "regression"})
public void myTest() {
    // Test code
}
```

Run by group:
```bash
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression,responsive
```

## ⚙️ Configuration

Edit `src/main/resources/config.properties`:

```properties
base.url=https://your-app.com
browser=chromium
headless=false
timeout=30000
```

## 🐛 Troubleshooting

### Issue: Browser not found
**Solution**: Install Playwright browsers
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### Issue: Tests fail in CI
**Solution**: 
1. Set `headless=true` in config
2. Verify browser installation in CI pipeline
3. Check timeout values

### Issue: Config file not found
**Solution**: Ensure `config.properties` is in `src/main/resources/`

## 📚 Next Steps

1. Read the [README.md](README.md) for detailed documentation
2. Explore sample tests in `src/test/java/com/automation/tests/`
3. Check out Page Objects in `src/main/java/com/automation/pages/`
4. Review CI/CD pipeline in `.github/workflows/playwright.yml`

---

**Happy Testing! 🎉**

