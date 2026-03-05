package com.tictactoe.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameModel {
    private final List<String[]> history;
    private int currentMove;

    public GameModel() {
        history = new ArrayList<>();
        String[] initialBoard = new String[9];
        history.add(initialBoard);
        currentMove = 0;
    }

    public String[] getCurrentSquares() {
        return history.get(currentMove).clone();
    }

    public boolean isXNext() {
        return currentMove % 2 == 0;
    }

    public int getCurrentMove() {
        return currentMove;
    }

    public List<String[]> getHistory() {
        return history;
    }

    public void play(int index) {
        String[] squares = getCurrentSquares();
        if (squares[index] != null || calculateWinner(squares) != null) {
            return;
        }

        squares[index] = isXNext() ? "X" : "O";
        
        // Truncate future history if making a new move after jumping back
        while (history.size() > currentMove + 1) {
            history.remove(history.size() - 1);
        }
        
        history.add(squares);
        currentMove++;
    }

    public void jumpTo(int move) {
        if (move >= 0 && move < history.size()) {
            currentMove = move;
        }
    }

    public WinResult checkWinner() {
        return calculateWinner(getCurrentSquares());
    }

    private WinResult calculateWinner(String[] squares) {
        int[][] lines = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // cols
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };
        for (int[] line : lines) {
            if (squares[line[0]] != null && 
                squares[line[0]].equals(squares[line[1]]) && 
                squares[line[0]].equals(squares[line[2]])) {
                return new WinResult(squares[line[0]], line);
            }
        }
        return null; // No winner
    }

    public boolean isDraw() {
        if (checkWinner() != null) return false;
        String[] sq = getCurrentSquares();
        for (String s : sq) {
            if (s == null) return false;
        }
        return true;
    }

    public static class WinResult {
        public final String winner;
        public final int[] winningLine;

        public WinResult(String winner, int[] winningLine) {
            this.winner = winner;
            this.winningLine = winningLine;
        }
    }
}
