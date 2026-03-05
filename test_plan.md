# QA Test Plan (Java Desktop)

## Persona: QA Architect

### Unit Test Patterns
Use JUnit 5 for isolating testing the `GameModel`.
- `calculateWinner(squares)`: Mock arrays of Strings of length 9 and assert the `WinResult` object correctly identifies rows, cols, and diagonals.
- `jumpTo(move)`: Generate a 5-move deep history, call `jumpTo(2)`, assert `getCurrentMove() == 2`. Follow with a `play()` and assert `getHistory().size() == 4` (truncation working properly).
- `isDraw()`: Inject a full board without a winner and assert `isDraw() == true`.

### Integration Test Scenarios
- **Controller-Model Wiring**: Instantiate Model, View, and Controller. Programmatically trigger `doClick()` on `boardButtons[0]`. Assert that `model.getCurrentSquares()[0]` equals "X".

### E2E Test Flows with User Stories
Testing Swing is typically done via `AssertJ Swing` or similar UI runners, but manual flows remain standard.
- **User Story**: As a user, I want to play a complete game until a win, and then jump back in time to try a different move.
  - **Steps**:
    1. Launch the executable Jar.
    2. Click top-left button. "X" appears in pink.
    3. Click top-middle button. "O" appears in teal.
    4. Click center button. "X" appears.
    5. Click top-right button. "O" appears.
    6. Click bottom-right button. "X" appears.
    7. Verify status label reads "Winner: X" in green font.
    8. Verify winning squares background changes to green.
    9. Click "Go to move #3" on the history JList panel on the right.
    10. Verify board reflects state exactly at move 3 ("X" at 0, "O" at 1, "X" at 4), and colors reset to normal.

### CI/CD Pipeline Configuration (Proposed)
```yaml
name: Maven Java CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    - name: Build with Maven
      run: mvn -B package --file pom.xml
```
