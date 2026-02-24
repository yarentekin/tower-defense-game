import javax.swing.*;
import java.awt.*;

public class MapSelectionWindow extends JDialog {
    private String selectedDifficulty = null;
    private MainMenu parent;
    private String currentUser;
    
    public MapSelectionWindow(MainMenu parent, String username) {
        super(parent, "Select Map", true);
        this.parent = parent;
        this.currentUser = username;
        
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 30, 50));
        JLabel title = new JLabel("SELECT MAP", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        
        JPanel mapPanel = new JPanel();
        mapPanel.setLayout(new GridLayout(3, 1, 20, 20));
        mapPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        mapPanel.setBackground(Color.WHITE);
        
        JButton easyButton = createMapButton("EASY", 
            "• Slower enemies\n• More starting funds\n• Longer path\n• Perfect for beginners", 
            Color.GREEN);
        easyButton.addActionListener(e -> selectMap("Easy"));
        
        JButton mediumButton = createMapButton("MEDIUM", 
            "• Balanced difficulty\n• Standard path length\n• Moderate enemy speed\n• Recommended for most players", 
            Color.YELLOW);
        mediumButton.addActionListener(e -> selectMap("Medium"));
        
        JButton hardButton = createMapButton("HARD", 
            "• Fast enemies\n• Less starting funds\n• Complex path\n• For experienced players", 
            Color.RED);
        hardButton.addActionListener(e -> selectMap("Hard"));
        
        mapPanel.add(easyButton);
        mapPanel.add(mediumButton);
        mapPanel.add(hardButton);
        
        JPanel buttonPanel = new JPanel();
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setPreferredSize(new Dimension(100, 35));
        buttonPanel.add(cancelButton);
        
        add(titlePanel, BorderLayout.NORTH);
        add(mapPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private JButton createMapButton(String title, String description, Color color) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setPreferredSize(new Dimension(400, 80));
        button.setBackground(color);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        
        JTextArea descArea = new JTextArea(description);
        descArea.setFont(new Font("Arial", Font.PLAIN, 11));
        descArea.setForeground(Color.BLACK);
        descArea.setBackground(color);
        descArea.setEditable(false);
        descArea.setOpaque(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        
        button.add(titleLabel, BorderLayout.NORTH);
        button.add(descArea, BorderLayout.CENTER);
        
        return button;
    }
    
    private void selectMap(String difficulty) {
        selectedDifficulty = difficulty;
        dispose();
        parent.startGameWithMap(currentUser, difficulty);
    }
    
    public String getSelectedDifficulty() {
        return selectedDifficulty;
    }
}

