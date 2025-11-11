import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BattleshipGame extends JFrame {
    private GameBoard board;
    private JButton[][] buttons;
    private JLabel missCounterLabel;
    private JLabel strikeCounterLabel;
    private JLabel totalHitsLabel;
    private JLabel totalMissesLabel;
    private int missCounter = 0;
    private int strikeCounter = 0;

    public BattleshipGame() {
        board = new GameBoard(10, 10);
        board.placeShips();
        setTitle("Battleship Game");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(1, 4));
        missCounterLabel = new JLabel("Miss Counter: 0");
        strikeCounterLabel = new JLabel("Strike Counter: 0");
        totalHitsLabel = new JLabel("Total Hits: 0");
        totalMissesLabel = new JLabel("Total Misses: 0");

        topPanel.add(missCounterLabel);
        topPanel.add(strikeCounterLabel);
        topPanel.add(totalHitsLabel);
        topPanel.add(totalMissesLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(10, 10));
        buttons = new JButton[10][10];

        for(int r = 0; r < 10; r++) {
            for(int c = 0; c < 10; c++){
                JButton button = new JButton("");
                button.setBackground(Color.CYAN);
                int row = r;
                int col = c;
                button.addActionListener(e -> handleClick(row, col, button));
                buttons[r][c] = button;
                gridPanel.add(button);
            }
        }

        add(gridPanel, BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel();
        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> System.exit(0));
        bottomPanel.add(quitBtn);
        add(bottomPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    public void handleClick(int row, int col, JButton button) {
        for(Ship ship : board.getShips()) {
            if(ship.isOccupied(row, col)) {
                ship.hit();
                button.setText("X");
                button.setBackground(Color.RED);
                board.addHit();
                missCounter = 0;
                totalHitsLabel.setText("Total Hits: " + board.getHits());
                missCounterLabel.setText("Miss Counter: " + missCounter);
                if(ship.isSunk()){
                    JOptionPane.showMessageDialog(this, "Ship Sunk!");
                }
                if(board.getHits() == 17) {
                    int choice = JOptionPane.showConfirmDialog(this, "You Won! Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                    if(choice == JOptionPane.YES_OPTION){
                        resetGame();
                    } else {
                        System.exit(0);
                    }
                }
                button.setEnabled(false);
                return;
            }
        }

        button.setText("M");
        button.setBackground(Color.YELLOW);
        board.addMiss();
        missCounter++;
        if(missCounter == 5){
            strikeCounter++;
            missCounter = 0;
            strikeCounterLabel.setText("Strike Counter: " + strikeCounter);
            if(strikeCounter == 3) {
                int choice = JOptionPane.showConfirmDialog(this, "You Lost! Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
                if(choice == JOptionPane.YES_OPTION){
                    resetGame();
                } else {
                    System.exit(0);
                }
            }
        }
        totalMissesLabel.setText("Total Misses: " + board.getMisses());
        missCounterLabel.setText("Miss Counter: " + missCounter);
        button.setEnabled(false);
    }

    public void resetGame() {
        board = new GameBoard(10, 10);
        board.placeShips();
        missCounter = 0;
        strikeCounter = 0;
        missCounterLabel.setText("Miss Counter: 0");
        strikeCounterLabel.setText("Strike Counter: 0");
        totalHitsLabel.setText("Total Hits: 0");
        totalMissesLabel.setText("Total Misses: 0");
        for(int r=0; r<10; r++) {
            for(int c=0; c<10; c++) {
                buttons[r][c].setText("");
                buttons[r][c].setBackground(Color.CYAN);
                buttons[r][c].setEnabled(true);
            }
        }
    }

    public static void main(String[] args) {
        new BattleshipGame();
    }
}