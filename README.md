# SM – Network Learning Android Application

**SM** is an Android educational application designed to help students learn and practice computer networking concepts through interactive learning resources.

## Features

- **User Authentication:** Registration and login using a local SQLite database.
- **Networking Courses:** PDF learning materials covering App Réseau, HTTP, and DNS.
- **Interactive Quizzes:** Multiple-choice questions about Networking, HTTP, and DNS, with randomized question order and score calculation.
- **Educational Videos:** Access to external YouTube learning resources.
- **User Profile:** Personal account information.
- **Notifications:** Built-in Android notification functionality.
- **Contact Us:** Contact form connected to a PHP endpoint.

## Technologies Used

- Java
- Android Studio
- Android SDK
- XML Layouts
- SQLite Database
- Gradle
- JSON
- PHP (contact form endpoint)

## Project Structure

```text
SM/
├── app/
│   └── src/main/
│       ├── java/
│       ├── res/
│       ├── assets/
│       └── AndroidManifest.xml
├── gradle/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
└── README.md
```

## Installation and Setup

1. Clone this repository.
2. Open the project in Android Studio.
3. Open the folder containing `settings.gradle`.
4. Sync the project with Gradle.
5. Run the application on an Android emulator or a physical device.

## Database

The application currently uses SQLite for local user registration and authentication.

The database is named `Suna.db` and contains a `users` table.

## Project Purpose

This project was developed as an educational Android development project to combine mobile application development with computer networking learning.

## Project Status

Academic project – under development.
