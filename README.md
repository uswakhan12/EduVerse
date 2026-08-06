# EduVerse

EduVerse is a JavaFX-based desktop application for educational user management with role-based login support.

## Overview

- Built with Java 25 and JavaFX 25
- Uses Maven for build and dependency management
- Includes authentication flow for Admin, Instructor, and Student roles
- Stores user data in a local CSV file under `data/users.csv`

## Features

- Login screen with role detection
- Registration flow for new users
- Separate dashboard screens for Admin, Instructor, and Student users
- Simple file-based persistence for users

## Requirements

- Java 25 SDK
- Maven
- Internet access for initial dependency download

## Build and Run

From the project root:

```bash
mvn clean package
mvn javafx:run
```

If you only want to run the app without packaging first:

```bash
mvn javafx:run
```

## Project Structure

- `src/main/java` - Java source code
- `src/main/resources` - FXML views and resources
- `target` - Maven build output (ignored by git)
- `data/users.csv` - generated user storage file

## Notes

- A `.gitignore` file is included to ignore build artifacts and editor settings.
- The app uses local file storage, so `data` is created on demand.
