import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameWindow extends JFrame {
    private GameEngine gameEngine;
    private GamePanel gamePanel;
    private JLabel fundsLabel;
    private JLabel healthLabel;
    private JLabel defeatedLabel;
    private JLabel waveLabel;
    private JButton pauseButton;
    private JButton leaveButton;
    private TowerSelectionBar towerBar;
    private String currentUser;
    private MainMenu mainMenu;
    private boolean isPaused = false;
    
    public GameWindow(MainMenu mainMenu, String username, String difficulty) {
        this.mainMenu = mainMenu;
        this.currentUser = username;
        
        setTitle("Tower Defense - " + difficulty + " Map");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        initComponents(difficulty);
        layoutComponents();
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleLeave();
            }
        });
    }
    
    private void initComponents(String difficulty) {
        gameEngine = new GameEngine(this, currentUser, difficulty);
        gamePanel = new GamePanel(gameEngine);
        
        fundsLabel = new JLabel("Funds: $1000");
        fundsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        fundsLabel.setForeground(Color.GREEN);
        
        healthLabel = new JLabel("Health: 100%");
        healthLabel.setFont(new Font("Arial", Font.BOLD, 16));
        healthLabel.setForeground(Color.RED);
        
        defeatedLabel = new JLabel("Defeated: 0");
        defeatedLabel.setFont(new Font("Arial", Font.BOLD, 16));
        defeatedLabel.setForeground(Color.CYAN);
        
        waveLabel = new JLabel("Wave: 1");
        waveLabel.setFont(new Font("Arial", Font.BOLD, 16));
        waveLabel.setForeground(Color.YELLOW);
        
        pauseButton = new JButton("⏸");
        pauseButton.setFont(new Font("Arial", Font.BOLD, 20));
        pauseButton.addActionListener(e -> togglePause());
        
        leaveButton = new JButton("Leave");
        leaveButton.addActionListener(e -> handleLeave());
        
        towerBar = new TowerSelectionBar(gameEngine);
        
        gameEngine.setGamePanel(gamePanel);
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(40, 40, 40));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setBackground(new Color(40, 40, 40));
        leftPanel.add(fundsLabel);
        leftPanel.add(Box.createHorizontalStrut(20));
        leftPanel.add(healthLabel);
        leftPanel.add(Box.createHorizontalStrut(20));
        leftPanel.add(defeatedLabel);
        leftPanel.add(Box.createHorizontalStrut(20));
        leftPanel.add(waveLabel);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setBackground(new Color(40, 40, 40));
        rightPanel.add(pauseButton);
        rightPanel.add(Box.createHorizontalStrut(10));
        rightPanel.add(leaveButton);
        
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(rightPanel, BorderLayout.EAST);
        
        JPanel towerBarPanel = new JPanel();
        towerBarPanel.setBackground(new Color(50, 50, 50));
        towerBarPanel.add(towerBar);
        
        add(topPanel, BorderLayout.NORTH);
        add(towerBarPanel, BorderLayout.SOUTH);
        add(gamePanel, BorderLayout.CENTER);
        
        gamePanel.requestFocus();
        
        gameEngine.start();
    }
    
    private void togglePause() {
        isPaused = !isPaused;
        gameEngine.setPaused(isPaused);
        if (isPaused) {
            pauseButton.setText("▶");
        } else {
            pauseButton.setText("⏸");
        }
    }
    
    private void handleLeave() {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to leave the game?",
            "Leave Game",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (option == JOptionPane.YES_OPTION) {
            gameEngine.endGame(false);
            dispose();
            mainMenu.returnToMenu();
        }
    }
    
    public void updateUI(int funds, int health, int defeated, int wave) {
        fundsLabel.setText("Funds: $" + funds);
        healthLabel.setText("Health: " + health + "%");
        defeatedLabel.setText("Defeated: " + defeated);
        waveLabel.setText("Wave: " + wave);
    }
    
    public void gameEnded(boolean won, int score) {
        String message = won ? "Congratulations! You won!" : "Game Over!";
        JOptionPane.showMessageDialog(
            this,
            message + "\nFinal Score: " + score,
            "Game Ended",
            JOptionPane.INFORMATION_MESSAGE
        );
        dispose();
        mainMenu.returnToMenu();
    }
}

