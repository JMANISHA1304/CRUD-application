# CRUD App - Kotlin & Jetpack Compose

A simple CRUD (Create, Read, Update, Delete) application built with Kotlin and Jetpack Compose for Android.

## Features

- **Create**: Add new users with name, email, and phone
- **Read**: View all users in a scrollable list
- **Update**: Edit existing user information
- **Delete**: Remove users with confirmation dialog

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Dependency Injection**: Hilt
- **Navigation**: Navigation Compose
- **State Management**: StateFlow

## Project Structure

```
app/
├── src/main/java/com/example/crudapp/
│   ├── data/                    # Data layer
│   │   ├── User.kt             # User entity
│   │   ├── UserDao.kt          # Data Access Object
│   │   ├── AppDatabase.kt      # Room database
│   │   └── UserRepository.kt   # Repository pattern
│   ├── ui/                     # UI layer
│   │   ├── UserViewModel.kt    # ViewModel
│   │   ├── UserListScreen.kt   # User list screen
│   │   ├── AddEditUserScreen.kt # Add/Edit user screen
│   │   └── theme/              # Material Design theme
│   ├── navigation/             # Navigation
│   │   └── Navigation.kt       # Navigation setup
│   ├── di/                     # Dependency Injection
│   │   └── DatabaseModule.kt   # Hilt modules
│   ├── MainActivity.kt         # Main activity
│   └── CrudApplication.kt      # Application class
```

## Getting Started

1. **Prerequisites**
   - Android Studio Hedgehog or later
   - JDK 8 or later
   - Android SDK API 24 or later

2. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd crud-app
   ```

3. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project folder and select it

4. **Build and Run**
   - Sync the project with Gradle files
   - Connect an Android device or start an emulator
   - Click the "Run" button or press Shift+F10

## Screenshots

The app includes:
- A main screen showing all users in cards
- Add/Edit screen with form fields for user information
- Delete confirmation dialog
- Material Design 3 UI components

## Architecture

This app follows the MVVM (Model-View-ViewModel) architecture pattern:

- **Model**: User entity and Room database
- **View**: Jetpack Compose UI screens
- **ViewModel**: UserViewModel handling business logic and state

## Dependencies

- **Compose BOM**: 2023.10.01
- **Room**: 2.6.0
- **Hilt**: 2.48
- **Navigation Compose**: 2.7.5
- **Material 3**: Latest

## License

This project is open source and available under the MIT License.
