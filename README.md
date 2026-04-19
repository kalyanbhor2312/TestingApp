# AppTesting - Task Manager

A simple Android application built with Jetpack Compose to demonstrate modern Android development practices, including Clean Architecture principles, Flow, and comprehensive testing.

## Project Structure

The project follows a modularized-style structure within the `:app` module, separating concerns into `data` and `ui` layers.

### Data Layer (`com.kb.apptesting.data`)
- **Task.kt**: A data class representing a task with an `id`, `title`, and `isCompleted` status.
- **TaskRepository.kt**: An interface and its implementation (`TaskRepositoryImpl`) that manages the task list using a `MutableStateFlow`. It provides methods to get tasks as a `Flow`, add new tasks, and toggle completion status.

### UI Layer (`com.kb.apptesting.ui`)
- **TaskViewModel.kt**: A `ViewModel` that interacts with the `TaskRepository`. It exposes the list of tasks as a `StateFlow` using `stateIn` for lifecycle-aware collection.
- **TaskScreen.kt**: A Composable function that defines the user interface. It features:
    - A `TextField` and `IconButton` to add new tasks.
    - A `LazyColumn` to display the list of tasks.
    - `Checkbox` and click interactions to toggle task completion.

### Main Entry Point
- **MainActivity.kt**: The main activity that sets up the `TaskViewModel` (ideally using Dependency Injection, though currently initialized directly) and displays the `TaskScreen`.

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Asynchronous Programming**: Coroutines & Flow
- **Architecture**: MVVM (Model-ViewModel-Intent)
- **Testing Libraries**:
    - **JUnit 4**: For unit testing.
    - **MockK**: For mocking dependencies.
    - **Turbine**: For testing Kotlin Flows.
    - **Kotlinx-Coroutines-Test**: For testing coroutines with `runTest` and `StandardTestDispatcher`.

## Testing

The project emphasizes robust testing across different layers:

### Unit Tests (`src/test`)
- **TaskRepositoryTest.kt**: Tests the repository logic for adding and toggling tasks.
- **TaskViewModelTest.kt**: Tests the `ViewModel` logic, ensuring it correctly interacts with the repository and exposes the expected state.

### Instrumented Tests (`src/androidTest`)
- **TaskUiTest.kt**: Uses Compose Test Rule to verify UI interactions, such as adding a task and seeing it appear in the list.

## How to Run
1. Clone the repository.
2. Open in Android Studio (Koala or later recommended).
3. Run the `:app:testDebugUnitTest` task to execute unit tests.
4. Run the `:app:connectedDebugAndroidTest` task (with a connected device/emulator) to execute UI tests.
5. Run the app on an emulator or physical device.
