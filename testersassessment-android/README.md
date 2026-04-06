# Test assignment

# ReferenceAndroid - Test Automation Project

> **Author:** Ankit Saluja | **Role:** Automation QA

---

## Project Overview

This project is an Android Test Automation framework built using **Espresso** and **Page Object Model (POM)** design pattern for the `ReferenceAndroid` application.

The framework automates UI tests for the `MainActivity` of the app, covering key user interactions and UI validations.

---

## Project Structure

```
testersassessment-android/
├── app/
│   └── src/
│       ├── main/
│       │   └── java/com/abnamro/apps/referenceandroid/
│       │       └── MainActivity.java
│       └── androidTest/
│           └── java/com/abnamro/apps/referenceandroid/
│               ├── pages/
│               │   └── MainActivityPage.java    ← Page Object (locators + actions + assertions)
│               └── MainActivityTest.java        ← Test Class (test logic)
├── fastlane/
│   ├── Fastfile                                 ← Lane definitions
│   └── Appfile                                  ← App package name & credentials
├── Gemfile                                      ← Ruby gem dependencies
├── Gemfile.lock                                 ← Auto-generated locked gem versions
└── README.md                                    ← Project documentation
```

---

## Test Cases

| No. | Test Case | Description |
|-----|-----------|-------------|
| TC01 | `shouldDisplayHelloWorldTextOnLaunch` | Verifies "Hello World!" text is visible on app launch |
| TC02 | `shouldDisplayCorrectToolbarTitle` | Verifies toolbar title is "ReferenceAndroid" |
| TC03 | `fabShouldBeVisibleAndEnabled` | Verifies FAB (Mail Icon) is visible and enabled |
| TC04 | `shouldShowSnackbarMessageWhenMailIconIsClicked` | Verifies Snackbar appears after clicking Mail Icon |
| TC05 | `shouldDisplaySettingsMenuItem` | Verifies Settings option is visible in overflow menu |
| TC06 | `snackbarShouldDisappearAfterTimeout` | Verifies Snackbar disappears after 3 seconds |
| TC07 | `shouldRetainUiStateOnRotation` | Verifies Snackbar is visible after device rotation ⚠️ |

> ⚠️ **Known Bug - TC07:** Snackbar disappears immediately after device rotation to landscape mode.

---

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 11+ | Programming Language |
| Android SDK | 33+ | Android Development |
| Espresso | 3.5.1 | UI Test Framework |
| JUnit4 | 4.13.2 | Test Runner |
| Fastlane | 2.220.0+ | CI/CD Automation |
| Bundler | 2.4.0+ | Ruby Gem Manager |
| Gradle | 7.0+ | Build Tool |

---

## Prerequisites

Make sure you have the following installed:

```bash
# Check Java version (Java 11+ required)
java -version

# Check Android SDK
echo $ANDROID_HOME

# Check Ruby version (Ruby 2.7+ required)
ruby -v

# Check Bundler
bundler -v

# Check Fastlane
fastlane --version
```

---

## Setup & Installation

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd testersassessment-android
```

### 2. Install Ruby Dependencies

```bash
# Install Bundler
gem install bundler

# Install all gems including Fastlane
bundle install
```

### 3. Connect Android Device or Start Emulator

```bash
# Check connected devices
adb devices

# Start emulator (if not already running)
emulator -avd <your_avd_name>
```

---

##  How to Run Tests

### Option 1: Using Fastlane (Recommended)

```bash
# Run all tests
bundle exec fastlane test

# Run only Espresso instrumented tests
bundle exec fastlane android run_tests

# Clean and run tests
bundle exec fastlane android clean_and_test

# Full CI pipeline (clean + build + test)
bundle exec fastlane android ci_pipeline
```

### Option 2: Using Gradle

```bash
# Run all instrumented tests
./gradlew connectedAndroidTest

# Clean and run all instrumented tests
./gradlew clean connectedAndroidTest

# Run a specific test class
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.abnamro.apps.referenceandroid.MainActivityTest

# Run a specific test method
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.abnamro.apps.referenceandroid.MainActivityTest#shouldDisplayHelloWorldTextOnLaunch
```

### Option 3: Using Android Studio

```
1. Open the project in Android Studio
2. Navigate to MainActivityTest.java
3. Right-click on the class or method
4. Select "Run 'MainActivityTest'"
```

---

## 📊 Available Fastlane Lanes

| Lane | Command | Description |
|------|---------|-------------|
| `test` | `bundle exec fastlane test` | Clean, build & run all tests |
| `deploy` | `bundle exec fastlane deploy` | Build release APK |
| `ci` | `bundle exec fastlane ci` | Run test + deploy |
| `run_tests` | `bundle exec fastlane android run_tests` | Run Espresso tests |
| `clean_and_test` | `bundle exec fastlane android clean_and_test` | Clean + run tests |
| `build` | `bundle exec fastlane android build` | Build debug APK |
| `build_release` | `bundle exec fastlane android build_release` | Build release APK |
| `ci_pipeline` | `bundle exec fastlane android ci_pipeline` | Full CI pipeline |
| `deploy_to_store` | `bundle exec fastlane android deploy_to_store` | Deploy to Play Store |

---

## Design Pattern - Page Object Model (POM)

This project follows the **Page Object Model** design pattern:

```
MainActivityPage.java
├── Element Locators    ← String constants for UI elements
├── Actions             ← Methods that interact with UI (click, scroll, etc.)
└── Assertions          ← Methods that verify UI state
```

### Benefits:
- ✅ **Separation of Concerns** - Page objects handle UI, tests handle logic
- ✅ **Reusability** - Page methods reused across multiple test classes
- ✅ **Method Chaining** - Fluent API using `return this`
- ✅ **Maintainability** - UI changes only require updates in Page class
- ✅ **Readability** - Tests read like plain English

---

## Test Results Location

After running tests, results can be found at:

```
app/build/reports/androidTests/connected/index.html
```

```bash
# Open test report in browser
open app/build/reports/androidTests/connected/index.html
```

---

## Known Bugs

| Bug | Test Case | Description |
|-----|-----------|-------------|
| UI State on Rotation | TC07 | Snackbar disappears immediately after rotating device to landscape mode |

---

## 📞 Contact

**Ankit Saluja**  
Automation QA Engineer














We are looking for Automation Engineers that have the mindset "only the sky is the limit" and "automation doesn't stop at testing, it's just a beginning!" ;)

The purpose of this test assignment is to assess the applicant's automation skills, allowing him/her to show the best they can do and how fast they can learn.
It is an open assignment. There is no the right answer and there is no end goal other than proving yourself. Surprise us!

Make sure that you give detailed comments or descriptions of your tests.
When the assignment is complete, please push your solution to Github(Gitlab) and send us the link 

If you have any questions, please contact us back.

Good luck.

PS. We don't expect you to spend weeks (and sleepless nights) on doing it. Lets see how far you can get in 6-10 hours. We want to see how you approach and solve problems.

PSPS. Please use mobile native tools. (Tests written on Java are accepted too)


