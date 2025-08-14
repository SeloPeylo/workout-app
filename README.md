# Workout Tracker Android App

This is a boilerplate code for an Android app to track your workouts. The app is able to communicate with LLMs to receive workout/training advice and workout-plans based on the tracked workouts and data.

## Features

*   **Workout Tracking:** Log your workouts and exercises.
*   **LLM Integration:** Get workout advice from a Large Language Model.
*   **Clean Architecture:** Built with MVVM, Use Cases, and a Repository pattern.
*   **Modern Tech Stack:** Kotlin, Jetpack Compose, Hilt, Room, Retrofit.

## Getting Started

### Prerequisites

*   Android Studio
*   An LLM API Key (e.g., from OpenAI)

### Building and Running

1.  Clone the repository.
2.  Open the project in Android Studio.
3.  Replace `"YOUR_API_KEY"` in `app/src/main/java/com/example/workouttracker/data/repository/WorkoutRepositoryImpl.kt` with your actual LLM API key.
4.  Build and run the app on an emulator or a physical device.

## Architecture

The app follows a clean architecture pattern, with three main layers:

*   **Data Layer:** Handles data sources, including the local Room database and the remote LLM API.
*   **Domain Layer:** Contains the business logic of the app, encapsulated in use cases.
*   **UI Layer:** The user interface, built with Jetpack Compose and managed by ViewModels.

## Dependencies

*   [Jetpack Compose](https://developer.android.com/jetpack/compose) for the UI.
*   [Hilt](https://dagger.dev/hilt/) for dependency injection.
*   [Room](https://developer.android.com/jetpack/androidx/releases/room) for local data storage.
*   [Retrofit](https://square.github.io/retrofit/) for networking.
*   [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) for asynchronous programming.
