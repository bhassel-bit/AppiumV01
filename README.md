# Appium Mobile Test Automation

## Project Overview

An Android mobile automation project using Appium, Java, and TestNG to validate the functionality of the General Store application. The project covers application navigation, form validation, product selection, shopping cart functionality, and mobile gesture automation.

## Technologies Used

- Java
- Appium 3.1.2
- UiAutomator2 6.7.1
- Selenium WebDriver
- TestNG
- Maven
- Android Studio
- Appium Inspector
- Eclipse IDE
- Git and GitHub

## Automated Test Cases

| Test Case | Description | Status |
|---|---|---|
| LaunchApp | Validates successful application launch | Passed |
| LetsShop | Validates navigation to the products page | Passed |
| ValidateToastMessage | Validates required name field error message | Passed |
| ShopSelectingUnitedStates | Validates country selection and shopping functionality | Passed |
| AddToCart | Validates product scrolling, selection, and shopping cart functionality | Passed |
| TermsAndConditions | Validates long-press gesture and Terms and Conditions dialog | Passed |

## Automation Coverage

- Application launch and initialization
- Mobile element identification
- Text field interaction
- Dropdown selection
- Toast message validation
- Screen navigation
- Mobile scrolling gestures
- Long-press gestures
- Product selection
- Shopping cart validation
- Dialog validation
- Automated driver initialization and cleanup
- TestNG suite execution

## Test Results

| Metric | Result |
|---|---|
| Total Tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Skipped | 0 |
| Pass Rate | 100% |
| Execution Time | 2 minutes, 8 seconds |

## Test Environment

- Device: Google Pixel 4 Emulator
- Operating System: Android 11
- API Level: 30
- Architecture: x86_64
- Appium Server: http://127.0.0.1:4723
- Automation Driver: UiAutomator2

## Execution Instructions

1. Install the required dependencies.
2. Launch the Android emulator using Android Studio.
3. Start the Appium server.
4. Ensure the General Store APK is available at the configured path.
5. Import the Maven project into Eclipse.
6. Run testng.xml as a TestNG Suite.
7. Review the automated test execution results.

## Author

**Brook Hassel**

Completed as part of the CloudBerry Automation training program using the provided course project, with updates to support mobile gesture automation, portable application paths, and reliable test execution.
