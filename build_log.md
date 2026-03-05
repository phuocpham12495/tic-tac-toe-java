# Build Log (Java Desktop)

## Persona: Build Observer

### Event Log

*   **[2026-03-05T16:54:00] Initialization**: Initialized project structure via standard Maven directories.
    *   *Rationale*: Standardized build architecture for Java.
*   **[2026-03-05T16:56:00] Architecture**: Decided on standard OOP Model-View-Controller for Swing.
    *   *Rationale*: Clean separation of state (Model) from rendering (View) allows unit testing the game logic easily, avoiding messy UI-bound state bugs.
*   **[2026-03-05T16:58:00] Implementation Assembly**: Wired `GameModel`, `GameView`, and `GameController` together in `TicTacToe` entry point.
    *   *Rationale*: Kept component boundaries strict. Controller listens to View Actions and tells Model to update. Controller then observes Model state and updates View properties (colors, text) dynamically. Model handles History immutability directly via cloned arrays.
