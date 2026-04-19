# Android Testing Guide (MVVM)

This project demonstrates a complete testing strategy for an Android app using MVVM architecture.

## 1. Unit Testing (Data Layer)
**File:** `app/src/test/java/com/kb/apptesting/data/TaskRepositoryTest.kt`
- **Purpose:** Test business logic in isolation.
- **Tools:** JUnit 4, Kotlin Coroutines Test, Turbine (for Flow testing).
- **Key Concepts:**
    - Testing `StateFlow` and `Flow` emissions.
    - Using `runTest` for coroutines.

## 2. Mocking with MockK (ViewModel Layer)
**File:** `app/src/test/java/com/kb/apptesting/ui/TaskViewModelTest.kt`
- **Purpose:** Test ViewModel interactions with the repository without using the real implementation.
- **Tools:** MockK.
- **Key Concepts:**
    - `mockk()`: Create a mock object.
    - `every { ... } returns ...`: Stubbing regular functions.
    - `coEvery { ... } returns ...`: Stubbing suspend functions.
    - `coVerify { ... }`: Verifying calls to suspend functions.
    - `Dispatchers.setMain`: Swapping the Main dispatcher for tests.

## 3. UI Testing (Compose)
**File:** `app/src/androidTest/java/com/kb/apptesting/TaskUiTest.kt`
- **Purpose:** Verify the UI displays data correctly and responds to user input.
- **Tools:** Compose Test Rule, Espresso (under the hood).
- **Key Concepts:**
    - `createComposeRule()`: Rule to test Composables.
    - `onNodeWithText`, `onNodeWithContentDescription`: Finding UI elements.
    - `performTextInput`, `performClick`: Interacting with the UI.
    - `assertIsDisplayed`: Asserting UI state.

## How to Run Tests
- **Unit Tests:** Right-click the `test` folder and select "Run 'Tests in...'".
- **Instrumented Tests:** Right-click the `androidTest` folder and select "Run 'Tests in...'".
