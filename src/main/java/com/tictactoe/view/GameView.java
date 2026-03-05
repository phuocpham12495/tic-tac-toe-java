package com.tictactoe.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameView {
    public final JFrame frame;
    public final JButton[] boardButtons;
    public final DefaultListModel<String> historyListModel;
    public final JList<String> historyList;
    public final JLabel statusLabel;
    
    // Premium theme colors mimicking the web app
    public static final Color BG_COLOR = new Color(15, 23, 42); // #0f172a
    public static final Color PANEL_BG = new Color(30, 41, 59); // #1e293b
    public static final Color TEXT_PRIMARY = new Color(248, 250, 252); // #f8fafc
    public static final Color X_COLOR = new Color(236, 72, 153); // #ec4899
    public static final Color O_COLOR = new Color(45, 212, 191); // #2dd4bf
    public static final Color WIN_COLOR = new Color(16, 185, 129); // #10b981
    public static final Color BORDER_COLOR = new Color(255, 255, 255, 25);

    public GameView() {
        frame = new JFrame("Premium Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.getContentPane().setBackground(BG_COLOR);
        frame.setLayout(new BorderLayout(20, 20));

        // Header
        JLabel headerLabel = new JLabel("Premium Tic Tac Toe", SwingConstants.CENTER);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        headerLabel.setForeground(O_COLOR);
        headerLabel.setBorder(new EmptyBorder(20, 20, 10, 20));
        frame.add(headerLabel, BorderLayout.NORTH);

        // Center Panel (Board + Status)
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);
        
        statusLabel = new JLabel("Next player: X", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        statusLabel.setForeground(TEXT_PRIMARY);
        centerPanel.add(statusLabel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(PANEL_BG);
        boardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        boardButtons = new JButton[9];
        for (int i = 0; i < 9; i++) {
            JButton btn = new JButton("");
            btn.setFont(new Font("SansSerif", Font.BOLD, 48));
            btn.setFocusPainted(false);
            btn.setBackground(PANEL_BG.darker());
            btn.setForeground(TEXT_PRIMARY); // Will be set specific to X/O
            btn.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
            // Remove default Swing button styling to make it look flatter
            btn.setContentAreaFilled(false);
            btn.setOpaque(true);
            boardButtons[i] = btn;
            boardPanel.add(btn);
        }
        centerPanel.add(boardPanel, BorderLayout.CENTER);
        centerPanel.setBorder(new EmptyBorder(0, 40, 20, 20));
        frame.add(centerPanel, BorderLayout.CENTER);

        // Right Panel (History)
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBackground(PANEL_BG);
        historyPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel historyTitle = new JLabel("Move History", SwingConstants.CENTER);
        historyTitle.setForeground(TEXT_PRIMARY);
        historyTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        historyPanel.add(historyTitle, BorderLayout.NORTH);

        historyListModel = new DefaultListModel<>();
        historyListModel.addElement("Go to game start");
        historyList = new JList<>(historyListModel);
        historyList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        historyList.setBackground(PANEL_BG.darker());
        historyList.setForeground(TEXT_PRIMARY);
        historyList.setSelectionBackground(O_COLOR);
        historyList.setSelectionForeground(Color.WHITE);
        historyList.setFont(new Font("SansSerif", Font.PLAIN, 16));
        historyList.setSelectedIndex(0);

        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setPreferredSize(new Dimension(200, 0));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        historyPanel.add(scrollPane, BorderLayout.CENTER);
        historyPanel.setBorder(new EmptyBorder(0, 0, 20, 40));
        
        frame.add(historyPanel, BorderLayout.EAST);
        
        // Finalize
        frame.setLocationRelativeTo(null);
    }
}
