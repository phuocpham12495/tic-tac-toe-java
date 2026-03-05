package com.tictactoe.controller;

import com.tictactoe.model.GameModel;
import com.tictactoe.view.GameView;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class GameController {
    private final GameModel model;
    private final GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
        initController();
        updateView();
    }

    private void initController() {
        for (int i = 0; i < 9; i++) {
            final int index = i;
            view.boardButtons[i].addActionListener((ActionEvent e) -> {
                model.play(index);
                updateView();
            });
        }

        view.historyList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedIndex = view.historyList.getSelectedIndex();
                if (selectedIndex != -1 && selectedIndex != model.getCurrentMove()) {
                    model.jumpTo(selectedIndex);
                    updateView();
                }
            }
        });
    }

    private void updateView() {
        String[] squares = model.getCurrentSquares();
        GameModel.WinResult winResult = model.checkWinner();
        boolean isDraw = model.isDraw();

        // Update Board
        for (int i = 0; i < 9; i++) {
            view.boardButtons[i].setText(squares[i] == null ? "" : squares[i]);
            view.boardButtons[i].setBackground(GameView.PANEL_BG.darker()); // Reset
            
            if ("X".equals(squares[i])) {
                view.boardButtons[i].setForeground(GameView.X_COLOR);
            } else if ("O".equals(squares[i])) {
                view.boardButtons[i].setForeground(GameView.O_COLOR);
            }
        }

        // Highlight Winning Line
        if (winResult != null) {
            for (int idx : winResult.winningLine) {
                view.boardButtons[idx].setBackground(GameView.WIN_COLOR);
                view.boardButtons[idx].setForeground(GameView.TEXT_PRIMARY);
            }
        }

        // Update Status
        if (winResult != null) {
            view.statusLabel.setText("Winner: " + winResult.winner);
            view.statusLabel.setForeground(GameView.WIN_COLOR);
        } else if (isDraw) {
            view.statusLabel.setText("Draw!");
            view.statusLabel.setForeground(GameView.O_COLOR);
        } else {
            view.statusLabel.setText("Next player: " + (model.isXNext() ? "X" : "O"));
            view.statusLabel.setForeground(GameView.TEXT_PRIMARY);
        }

        // Update History List
        // Disable listener temporarily to avoid recursive loops while updating the model
        view.historyListModel.removeAllElements();
        for (int i = 0; i < model.getHistory().size(); i++) {
            String desc = (i == 0) ? "Go to game start" : "Go to move #" + i;
            view.historyListModel.addElement(desc);
        }
        
        // Reselect without triggering jump
        SwingUtilities.invokeLater(() -> view.historyList.setSelectedIndex(model.getCurrentMove()));
    }
}
