# Oxono

## Author
Kouokam Darlin

## Project description
Oxono is a strategy game inspired by tic-tac-toe, with extended mechanics that add more depth and complexity.  
The objective is to align symbols on the board while anticipating the opponent’s moves.  
The project is designed to demonstrate game logic, modular design, and clean code structure.

## Choice of Architecture
The architecture chosen for this project is **model-view-controller (MVC)**.

## Design Patterns
This project implements several design patterns to ensure clean architecture and maintainability:

- **Observer** – Keeps the game view updated whenever the model changes.
- **Command** – Manages user actions and enables undo/redo functionality.
- **Strategy** – Provides different AI behaviors through interchangeable algorithms.

## Artificial Intelligence
The AI is implemented using a simple **min-max algorithm**.  
Additionally, a **random AI** is available for variety in gameplay.

## Installation and Usage
To use the application, follow these steps:

1. Clone this repository
2. Go to the correct directory, containing the project:
   ```bash
   cd oxono\project
3. Start the project by running the command:
   ```bash
   mvn javafx:run
   ```
Make sure to have Maven installed, as well as Java.