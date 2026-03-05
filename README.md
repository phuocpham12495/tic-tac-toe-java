# Tic Tac Toe Java Setup Guide

## Persona: DevOps Engineer

This guide provides setup and local running instructions for the Tic Tac Toe Java Desktop app.

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Apache Maven (v3.0.0 or higher)

### Installation Steps
1. Navigate to the project directory:
   ```bash
   cd tic-tac-toe-java
   ```
2. Build the project and run tests:
   ```bash
   mvn clean package
   ```

### Local Application Startup
Run the compiled standalone executable JAR:
```bash
java -jar target/tic-tac-toe-java-1.0-SNAPSHOT.jar
```
*(Alternatively, via IDE: Run the `main` method in `src/main/java/com/tictactoe/TicTacToe.java`)*
