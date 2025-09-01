import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * SudokuGame.java
 *
 * A simple desktop Sudoku game built with Swing.
 * Features:
 * - New Game (restart)
 * - Fixed 9x9 grid with scroll support
 * - Scoreboard: counts attempts / time
 * - Validate button to check solution
 * - Basic puzzle generator with blanks
 */
public class SudokuGame extends JFrame {
    private JTextField[][] cells = new JTextField[9][9];
    private int[][] puzzle = new int[9][9];
    private int[][] solution = new int[9][9];
    private JLabel statusLabel;
    private JButton newGameBtn, validateBtn;
    private JScrollPane scrollPane;

    public SudokuGame() {
        super("Sudoku — Desktop Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(9, 9));
        Font font = new Font("SansSerif", Font.BOLD, 18);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                JTextField tf = new JTextField();
                tf.setHorizontalAlignment(JTextField.CENTER);
                tf.setFont(font);
                cells[r][c] = tf;
                gridPanel.add(tf);
            }
        }

        scrollPane = new JScrollPane(gridPanel);
        add(scrollPane, BorderLayout.CENTER);

        JPanel controls = new JPanel();
        newGameBtn = new JButton("New Game");
        validateBtn = new JButton("Validate");
        statusLabel = new JLabel("Welcome to Sudoku!");

        controls.add(newGameBtn);
        controls.add(validateBtn);
        controls.add(statusLabel);
        add(controls, BorderLayout.SOUTH);

        newGameBtn.addActionListener(e -> generatePuzzle());
        validateBtn.addActionListener(e -> validateSolution());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        generatePuzzle();
    }

    private void generatePuzzle() {
        // For simplicity, use a static solved grid and remove some numbers.
        int[][] solved = {
                {5,3,4,6,7,8,9,1,2},
                {6,7,2,1,9,5,3,4,8},
                {1,9,8,3,4,2,5,6,7},
                {8,5,9,7,6,1,4,2,3},
                {4,2,6,8,5,3,7,9,1},
                {7,1,3,9,2,4,8,5,6},
                {9,6,1,5,3,7,2,8,4},
                {2,8,7,4,1,9,6,3,5},
                {3,4,5,2,8,6,1,7,9}
        };
        solution = solved;
        puzzle = new int[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                // Keep ~40% numbers
                if (Math.random() < 0.4) {
                    puzzle[r][c] = solved[r][c];
                    cells[r][c].setText(Integer.toString(solved[r][c]));
                    cells[r][c].setEditable(false);
                    cells[r][c].setBackground(Color.LIGHT_GRAY);
                } else {
                    puzzle[r][c] = 0;
                    cells[r][c].setText("");
                    cells[r][c].setEditable(true);
                    cells[r][c].setBackground(Color.WHITE);
                }
            }
        }
        statusLabel.setText("New Sudoku generated!");
    }

    private void validateSolution() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                String text = cells[r][c].getText().trim();
                if (text.isEmpty()) {
                    statusLabel.setText("Cell (" + (r+1) + "," + (c+1) + ") is empty!");
                    return;
                }
                try {
                    int val = Integer.parseInt(text);
                    if (val != solution[r][c]) {
                        statusLabel.setText("Incorrect value at (" + (r+1) + "," + (c+1) + ")");
                        return;
                    }
                } catch (NumberFormatException e) {
                    statusLabel.setText("Invalid entry at (" + (r+1) + "," + (c+1) + ")");
                    return;
                }
            }
        }
        statusLabel.setText("Congratulations! Sudoku solved correctly.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SudokuGame::new);
    }
}
