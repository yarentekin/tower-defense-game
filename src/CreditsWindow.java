import javax.swing.*;
import java.awt.*;

public class CreditsWindow extends JDialog {
    
    public CreditsWindow(JFrame parent) {
        super(parent, "Credits", true);
        
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 30, 50));
        JLabel title = new JLabel("CREDITS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        contentPanel.setBackground(Color.WHITE);
        
        addCreditLine(contentPanel, "Tower Defense Game", Font.BOLD, 20);
        addCreditLine(contentPanel, "", Font.PLAIN, 10);
        addCreditLine(contentPanel, "Developed for CSE 212", Font.PLAIN, 14);
        addCreditLine(contentPanel, "", Font.PLAIN, 10);
        addCreditLine(contentPanel, "Game Features:", Font.BOLD, 16);
        addCreditLine(contentPanel, "• Multiple difficulty levels", Font.PLAIN, 12);
        addCreditLine(contentPanel, "• Three tower types", Font.PLAIN, 12);
        addCreditLine(contentPanel, "• Wave-based enemy system", Font.PLAIN, 12);
        addCreditLine(contentPanel, "• Score tracking", Font.PLAIN, 12);
        addCreditLine(contentPanel, "• User authentication", Font.PLAIN, 12);
        addCreditLine(contentPanel, "", Font.PLAIN, 10);
        addCreditLine(contentPanel, "Technologies Used:", Font.BOLD, 16);
        addCreditLine(contentPanel, "• Java Swing", Font.PLAIN, 12);
        addCreditLine(contentPanel, "• Java AWT", Font.PLAIN, 12);
        addCreditLine(contentPanel, "", Font.PLAIN, 10);
        addCreditLine(contentPanel, "© 2024 Tower Defense Game", Font.ITALIC, 12);
        
        JPanel buttonPanel = new JPanel();
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setPreferredSize(new Dimension(100, 35));
        buttonPanel.add(closeButton);
        
        add(titlePanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void addCreditLine(JPanel panel, String text, int style, int size) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", style, size));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
    }
}

