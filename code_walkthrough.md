# Code Walkthrough: Tic Tac Toe (Java Desktop)

## Persona: Senior Developer Mentor

This document highlights critical structural patterns applied to our Java native port.

### 1. Model-View-Controller (MVC) Separation
We strictly isolate state from rendering to make testing predictable and code readable.
```java
// From TicTacToe.java main entry
GameModel model = new GameModel();       // Pure logic. Not a single import javax.swing.*
GameView view = new GameView();          // Pure UI definitions + styling mapping
new GameController(model, view);         // The bridge wrapping actions into state -> UI changes
```

### 2. Immutability via Array Clonning
When managing state in the Model, particularly for "time travel" mechanics, modifying an existing object mutates the history. We must hand back clones.
```java
// From GameModel.java
private final List<String[]> history; // The definitive record of turns

public String[] getCurrentSquares() {
    // CRITICAL: We clone the array so the Controller/View can't 
    // inadvertently alter the model's history without calling play().
    return history.get(currentMove).clone();
}
```

### 3. Separation of Concerns in Event Binding 
Instead of buttons holding logic, the `GameController` registers listeners on the View's exported public fields components, passing index values back to the Model.
```java
// From GameController.java
// Arrow functions (lambdas) available since Java 8 make these callbacks extremely concise
view.boardButtons[i].addActionListener((ActionEvent e) -> {
    model.play(index); // Mutate State
    updateView();      // Synchronize View to State
});
```

### 4. Swing and The Event Dispatch Thread (EDT)
All Java Swing interaction MUST happen on the Event Dispatch Thread to prevent rendering artifacts or deadlocks.
```java
// From TicTacToe.java
SwingUtilities.invokeLater(() -> {
    // Initialization and component creation happens safely on the EDT
    ...
    view.frame.setVisible(true);
});
```
