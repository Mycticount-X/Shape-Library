## Shape Library

> School Project - Object Oriented Programming with Java

> Created by Mycticount-X (Michael Ahlovely Stevenson)

### Overview

This application is a simple shape library system built using Java. It demonstrates object-oriented principles and basic data management.

### Features

- **Package Structure:** The application resides in the `master` package and consists of four main classes:
    - **Shape:** Abstract base class representing a generic shape.
        - **Circle:** Inherits from `Shape` and represents a circle.
        - **Rectangle:** Inherits from `Shape` and represents a rectangle.
    - **Library:** Manages an `ArrayList` of `Circle` and `Rectangle` objects, providing supporting functions.
    - **App:** Contains the main method to run the application.
- **Clear Screen Functionality:** Uses `"\033[H\033[2J"` to clear the console screen for better user experience.
- **Sample Data:** Automatically loads three default sample shape for each shape type when the application starts.

### Getting Started

1. Clone the repository.
2. Open the project in your preferred Java IDE.
3. Run the `App` class to start the application.

### Notes

- The application is intended for educational purposes.
- Feel free to modify or extend the classes to add more features.

