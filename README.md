# Snake Game in Java

Classic **Snake** arcade game built from scratch in **Java**, applying Object-Oriented Programming (OOP) principles, custom 2D rendering, and keyboard event handling.

## Project Structure

The codebase is organized into six classes to separate game logic, entity state, and UI rendering:

- **`Main.java`**: Entry point (`main`) that initializes the application window and launches the game.
- **`PanelJuego.java`**: Game panel responsible for the main game loop, 2D graphics rendering, keyboard input controls, and collision/game-over detection.
- **`Serpiente.java`**: Models the snake entity, managing its body segments, movement, growth upon eating, and current direction.
- **`Comida.java`**: Handles food generation and positioning on the grid.
- **`Direccion.java`**: Defines the available movement directions (up, down, left, right).
- **`Punto.java`**: Represents `(x, y)` coordinates within the game board.

## How to Compile and Run

1. Make sure you have a **JDK** (Java Development Kit) installed with `javac` and `java` available.
2. Open a terminal in the folder containing the `.java` source files.
3. Compile the project:
   ```bash
   javac *.java
```
   *(Note: If your files include `package proyecto;` at the top and are placed inside a `proyecto` directory, compile from the parent folder using `javac proyecto/*.java`.)*
4. Run the main class:
   ```bash
   java Main
   ```
   *(If using `package proyecto;`, run `java proyecto.Main` from the parent folder.)*
