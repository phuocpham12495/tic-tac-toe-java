package com.tictactoe;

import com.tictactoe.controller.GameController;
import com.tictactoe.model.GameModel;
import com.tictactoe.view.GameView;

import javax.swing.*;

public class TicTacToe {
    public static void main(String[] args) {
        // Run completely on the EDT
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for tighter host integration before applying custom paints
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Ignore, proceed with default Metal
            }
            GameModel model = new GameModel();
            GameView view = new GameView();
            new GameController(model, view);
            
            view.frame.setVisible(true);
        });
    }
}
