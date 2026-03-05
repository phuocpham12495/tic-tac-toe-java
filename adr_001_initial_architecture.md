# ADR 001: Initial Architecture (Java Swing)

## Persona: Architecture Auditor

### Status
Accepted

### Context
We need to build a Tic Tac Toe desktop app in Java that tracks the history of moves, determines wins/draws, and has a premium aesthetic echoing our React/Vue web applications.

### Decision
- **Pattern Chosen**: Model-View-Controller (MVC). The `GameModel` holds pure logic and state history. The `GameView` manages all Swing rendering. The controller bridges interactions.
- **Dependencies Selected**:
  - `Java SE 17+` (standard Swing libraries)
  - `Maven` for build/test execution.
  - **Trade-offs**: Instead of using JavaFX, we opted for Swing because it is built into the JDK, minimizing required setup and external module paths, simplifying educational onboarding.
  - **Styling**: We will override `paintComponent` and set customized UI properties (colors, fonts, borders) to approximate a premium dark mode aesthetic without relying on external Look-And-Feel libraries.

### Consequences
- True desktop executable without a browser.
- Classic Java GUI educational value (Education Coordinator constraint).
- Readily extensible.
