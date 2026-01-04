# Login Page Updates

## ✅ Updates Completed

### 1. Test Credentials Updated
**File**: `src/main/java/com/automation/constants/TestConstants.java`

```java
TEST_USERNAME = "walker@yopmail.com"
TEST_PASSWORD = "Password@800"
```

### 2. Login Page Selectors Updated
**File**: `src/main/java/com/automation/pages/LoginPage.java`

#### Updated Selectors:
- **Username Field**: `input[placeholder='Enter your email']`
- **Password Field**: `input[placeholder='Enter your password']`
- **Login Button**: `button:has-text('Login')`
- **User Menu**: `.user-login-wrap` (appears after successful login)
- **Logout Button**: `h5:has-text('Logout')`
- **Confirm Button**: `button:has-text('Confirm')`

### 3. New Methods Added

#### `clickUserLoginMenu()`
- Clicks the user login menu (`.user-login-wrap`)

#### `clickConfirm()`
- Clicks the confirm button for logout confirmation

#### `logout()`
- Performs complete logout flow:
  1. Clicks user menu
  2. Clicks logout
  3. Clicks confirm if needed

#### `isUserMenuVisible()`
- Checks if user menu is visible (indicates user is logged in)

### 4. Login Success Detection Updated
- Now checks for `.user-login-wrap` menu visibility instead of success message
- More reliable way to detect successful login

## 🧪 Test Classes Ready

### LoginTest.java
- ✅ `testSuccessfulLogin()` - Tests login with valid credentials
- ✅ `testLoginWithInvalidCredentials()` - Tests login with invalid credentials
- ✅ `testLoginPageElements()` - Verifies all elements are visible

### SimpleCrossDeviceTest.java
- ✅ `testLoginPageVisibilityAcrossDevices()` - Tests visibility across all devices

## 🚀 How to Run

### Run Login Test
```bash
mvn clean test -Dtest=LoginTest
```

### Run Cross-Device Visibility Test
```bash
mvn clean test -Dtest=SimpleCrossDeviceTest#testLoginPageVisibilityAcrossDevices
```

### Run All Tests
```bash
mvn clean test
```

## 📋 Test Flow

1. **Navigate to Login Page**
   - Opens: `https://home-maintenance-service.weavers-web.com/login`

2. **Enter Credentials**
   - Username: `walker@yopmail.com`
   - Password: `Password@800`

3. **Click Login Button**
   - Clicks button with text "Login"

4. **Verify Success**
   - Checks if `.user-login-wrap` menu is visible

5. **Logout (if needed)**
   - Clicks user menu
   - Clicks "Logout" (h5 element)
   - Clicks "Confirm" button

## ✅ Ready to Test!

All selectors and credentials have been updated. The tests are ready to run!

---

**Updated**: 2025-12-19

