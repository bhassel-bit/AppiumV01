# Appium Mobile Test Automation

## Project Overview
An Android mobile automation project developed using Appium, Java, and TestNG to validate the functionality of the General Store application.

## Technologies Used
- Java
- Appium 3.1.2
- UiAutomator2 6.7.1
- TestNG
- Maven
- Android Studio
- Appium Inspector
- Eclipse IDE

## Automated Test Cases

| Test Case | Description | Status |
|---|---|---|
| LaunchApp | Validates successful application launch | Passed |
| LetsShop | Validates navigation to the products page | Passed |
| ValidateToastMessage | Validates required name field error message | Passed |
| ShopSelectingUnitedStates | Validates country selection and shopping functionality | Passed |

## Test Results
- Total tests: 4
- Passed: 4
- Failed: 0
- Skipped: 0
- Pass rate: 100%

## Test Environment
- Device: Google Pixel 4 Emulator
- Operating System: Android 11
- API Level: 30
- Architecture: x86_64

## Execution
1. Start the Android emulator.
2. Start the Appium server.
3. Ensure the General Store APK is available at the configured path.
4. Execute the testng.xml suite using TestNG.

## Author
Brook Hassel

Completed as part of the CloudBerry Automation training program using the provided course project.
