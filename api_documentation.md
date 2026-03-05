# Class Definition API (Java)

## Persona: Technical Writer

This internal Java application utilizes standard OOP classes rather than REST endpoints or Web Components. Below are the internal "API" definitions.

### `GameModel` Class API
Handles pure state data and validation.
- `public void play(int index)`: Makes a move at the specified index for the current player. Truncates history if jumping back.
- `public void jumpTo(int move)`: Moves the current time index to the specified move integer.
- `public WinResult checkWinner()`: Returns a `WinResult` object containing the `winner` (String) and `winningLine` (int[]), or `null` if no winner.
- `public boolean isDraw()`: Returns true if the board is full and `checkWinner()` is null.
- `public String[] getCurrentSquares()`: Returns a clone of the current String array representing board state.
- `public boolean isXNext()`: Returns true if the active turn is 'X'.
- `public List<String[]> getHistory()`: Returns the full move list history arrays.

### `GameView` Class API
Handles UI component exposure.
- `public final JFrame frame`: Main window.
- `public final JButton[] boardButtons`: Array of exactly 9 buttons representing cells.
- `public final JList<String> historyList`: The UI list element users click to time-travel.
- `public final DefaultListModel<String> historyListModel`: The underlying dataset for the list.
- `public final JLabel statusLabel`: Header reporting wins or turns.

### `GameController` Class API
- Wires the two. Listens for `ActionEvent` on `boardButtons` to trigger `model.play()`. Listens for `ListSelectionEvent` on `historyList` to trigger `model.jumpTo()`. Repaints the `GameView` dynamically.
