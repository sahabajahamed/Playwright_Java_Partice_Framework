# Cross-Device Responsive Test Guide

## Overview

The `CrossDeviceResponsiveTest` class runs the **same test across all devices** (Desktop, iPad, Mobile) to verify responsive behavior and functionality.

## Test Coverage

### Devices Tested:
1. **Desktop** - 1920x1080
2. **iPad Pro** - 1024x1366 (Tablet)
3. **iPhone 14** - 390x844 (Mobile)
4. **Pixel 7** - 412x915 (Mobile)

### Test Methods:

#### 1. `testLoginFunctionalityAcrossAllDevices`
- **Runs on**: All devices (via DataProvider)
- **Validates**:
  - Viewport dimensions
  - UI elements visibility
  - Login functionality
  - Page title
  - Device-specific behavior
- **Screenshots**: Captured for each device

#### 2. `testUIElementsVisibilityAcrossDevices`
- **Runs on**: All devices
- **Validates**: All UI elements are visible and accessible

#### 3. `testResponsiveBreakpoints`
- **Runs on**: All devices
- **Validates**: Responsive breakpoints (Mobile < 768px, Tablet 768-1024px, Desktop >= 1024px)

#### 4. `testFormInteractionAcrossDevices`
- **Runs on**: All devices
- **Validates**: Form interactions (typing, clicking) work correctly

## How to Run

### Run All Cross-Device Tests
```bash
mvn clean test -Dtest=CrossDeviceResponsiveTest
```

### Run Specific Test Method
```bash
# Run login functionality test across all devices
mvn clean test -Dtest=CrossDeviceResponsiveTest#testLoginFunctionalityAcrossAllDevices

# Run UI elements visibility test
mvn clean test -Dtest=CrossDeviceResponsiveTest#testUIElementsVisibilityAcrossDevices

# Run responsive breakpoints test
mvn clean test -Dtest=CrossDeviceResponsiveTest#testResponsiveBreakpoints

# Run form interaction test
mvn clean test -Dtest=CrossDeviceResponsiveTest#testFormInteractionAcrossDevices
```

### Run via TestNG XML
```bash
mvn clean test -DsuiteXmlFile=testng.xml -Dtest=CrossDeviceResponsiveTest
```

### Run Only Responsive Tests
```bash
mvn clean test -Dgroups=responsive
```

## Test Execution Flow

1. **DataProvider** provides device information:
   - Device name (e.g., "iPhone 14")
   - Device type (e.g., "Mobile")
   - Expected viewport width

2. **For each device**:
   - Creates browser context with device emulation
   - Navigates to login page
   - Validates viewport dimensions
   - Tests UI elements visibility
   - Tests login functionality
   - Captures screenshot
   - Validates device-specific behavior

3. **Results**:
   - Each device runs as a separate test execution
   - Screenshots saved per device
   - Allure report shows results for each device

## Expected Test Count

When you run `testLoginFunctionalityAcrossAllDevices`, it will execute **4 times** (once for each device):
- Desktop
- iPad Pro
- iPhone 14
- Pixel 7

Similarly, each test method runs 4 times (once per device).

## Screenshots

Screenshots are automatically captured and saved in:
```
target/screenshots/
├── desktop/
│   └── login_success_desktop_desktop_*.png
├── iPad Pro/
│   └── login_success_tablet_iPad Pro_*.png
├── iPhone 14/
│   └── login_success_mobile_iPhone 14_*.png
└── Pixel 7/
    └── login_success_mobile_Pixel 7_*.png
```

## Allure Reports

After running tests, generate Allure report:
```bash
mvn allure:serve
```

The report will show:
- Test results for each device
- Device information attachments
- Screenshots for each device
- Viewport validation results

## Example Output

```
[INFO] Running com.automation.tests.CrossDeviceResponsiveTest
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0

Test Results:
✓ testLoginFunctionalityAcrossAllDevices[Desktop] - PASSED
✓ testLoginFunctionalityAcrossAllDevices[iPad Pro] - PASSED
✓ testLoginFunctionalityAcrossAllDevices[iPhone 14] - PASSED
✓ testLoginFunctionalityAcrossAllDevices[Pixel 7] - PASSED
✓ testUIElementsVisibilityAcrossDevices[Desktop] - PASSED
✓ testUIElementsVisibilityAcrossDevices[iPad Pro] - PASSED
... (and so on)
```

## Adding More Devices

To add more devices, update the `getAllDevices()` DataProvider:

```java
@DataProvider(name = "allDevices")
public Object[][] getAllDevices() {
    return new Object[][]{
        {TestConstants.DEVICE_DESKTOP, "Desktop", 1920, 1920},
        {TestConstants.DEVICE_IPAD_PRO, "Tablet", 1024, 1024},
        {TestConstants.DEVICE_IPHONE_14, "Mobile", 390, 390},
        {TestConstants.DEVICE_PIXEL_7, "Mobile", 412, 412},
        // Add more devices here
        {"iPhone 13", "Mobile", 390, 390},
        {"Samsung Galaxy S21", "Mobile", 360, 800}
    };
}
```

## Troubleshooting

### Issue: Tests not running on all devices
**Solution**: Ensure DataProvider is correctly configured and device names match those in `DeviceConfig`.

### Issue: Viewport size mismatch
**Solution**: Check device configuration in `DeviceConfig.java` and update expected width values in DataProvider.

### Issue: Screenshots not captured
**Solution**: Verify `screenshot.path` in `config.properties` and ensure directory permissions.

---

**Happy Testing! 🚀**

