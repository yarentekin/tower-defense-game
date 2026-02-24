import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    private JButton startButton;
    private JButton loginButton;
    private JButton highScoresButton;
    private JButton creditsButton;
    private JButton exitButton;
    private String currentUser = null;
    private MenuBackgroundPanel backgroundPanel;
    private JLabel statusLabel;
    
    public MainMenu() {
        setTitle("Tower Defense - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initComponents();
        layoutComponents();
    }
    
    private void initComponents() {
        startButton = new JButton("Start Game");
        loginButton = new JButton("Login");
        highScoresButton = new JButton("High Scores");
        creditsButton = new JButton("Credits");
        exitButton = new JButton("Exit");
        
        startButton.addActionListener(e -> {
            if (currentUser == null) {
                JOptionPane.showMessageDialog(this, 
                    "Please login first!", 
                    "Login Required", 
                    JOptionPane.WARNING_MESSAGE);
                showLoginWindow();
            } else {
                showMapSelection();
            }
        });
        
        loginButton.addActionListener(e -> showLoginWindow());
        highScoresButton.addActionListener(e -> showHighScores());
        creditsButton.addActionListener(e -> showCredits());
        exitButton.addActionListener(e -> System.exit(0));
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        backgroundPanel = new MenuBackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(0, 0, 0, 180));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BorderLayout());
        JLabel title = new JLabel("TOWER DEFENSE", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 64));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        titlePanel.add(title, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(5, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 400, 40, 400));
        
        styleButton(startButton);
        styleButton(loginButton);
        styleButton(highScoresButton);
        styleButton(creditsButton);
        styleButton(exitButton);
        
        buttonPanel.add(startButton);
        buttonPanel.add(loginButton);
        buttonPanel.add(highScoresButton);
        buttonPanel.add(creditsButton);
        buttonPanel.add(exitButton);
        
        JPanel statusPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(0, 0, 0, 180));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        statusPanel.setOpaque(false);
        statusLabel = new JLabel("Not logged in");
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusPanel.add(statusLabel);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        backgroundPanel.add(titlePanel, BorderLayout.NORTH);
        backgroundPanel.add(buttonPanel, BorderLayout.CENTER);
        backgroundPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setPreferredSize(new Dimension(400, 60));
        button.setBackground(new Color(60, 60, 80, 220));
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(80, 80, 100, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(60, 60, 80, 220));
            }
        });
    }
    
    private void showLoginWindow() {
        LoginWindow loginWindow = new LoginWindow(this);
        loginWindow.setVisible(true);
    }
    
    public void setCurrentUser(String username) {
        this.currentUser = username;
        if (statusLabel != null) {
            statusLabel.setText("Logged in as: " + username);
        }
        JOptionPane.showMessageDialog(this, 
            "Welcome, " + username + "!", 
            "Login Successful", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showMapSelection() {
        MapSelectionWindow mapWindow = new MapSelectionWindow(this, currentUser);
        mapWindow.setVisible(true);
    }
    
    public void startGameWithMap(String username, String difficulty) {
        this.setVisible(false);
        GameWindow gameWindow = new GameWindow(this, username, difficulty);
        gameWindow.setVisible(true);
    }
    
    private void showHighScores() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, 
                "Please login first to view your scores!", 
                "Login Required", 
                JOptionPane.WARNING_MESSAGE);
            showLoginWindow();
        } else {
            HighScoresWindow scoresWindow = new HighScoresWindow(this, currentUser);
            scoresWindow.setVisible(true);
        }
    }
    
    private void showCredits() {
        CreditsWindow creditsWindow = new CreditsWindow(this);
        creditsWindow.setVisible(true);
    }
    
    public void returnToMenu() {
        this.setVisible(true);
    }
}

