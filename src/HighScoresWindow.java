import javax.swing.*;
import java.awt.*;
import java.util.List;
import utils.FileManager;

public class HighScoresWindow extends JDialog {
    private FileManager fileManager;
    private String currentUser;
    
    public HighScoresWindow(JFrame parent, String username) {
        super(parent, "High Scores", true);
        this.fileManager = new FileManager();
        this.currentUser = username;
        
        setSize(600, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 30, 50));
        JLabel title = new JLabel("HIGH SCORES", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        
        JPanel scoresPanel = new JPanel();
        scoresPanel.setLayout(new BorderLayout());
        
        String[] columnNames = {"Rank", "Score", "Level", "Completed", "Date & Time"};
        List<String> scores = fileManager.getScores(currentUser);
        
        scores.sort((a, b) -> {
            int scoreA = Integer.parseInt(a.split(",")[1]);
            int scoreB = Integer.parseInt(b.split(",")[1]);
            return Integer.compare(scoreB, scoreA);
        });
        
        int displayCount = Math.min(10, scores.size());
        Object[][] data = new Object[displayCount][5];
        
        for (int i = 0; i < displayCount; i++) {
            String[] parts = scores.get(i).split(",");
            data[i][0] = (i + 1);
            data[i][1] = parts[1];
            data[i][2] = parts[2];
            data[i][3] = parts[3].equals("true") ? "Yes" : "No";
            data[i][4] = parts[4];
        }
        
        JTable table = new JTable(data, columnNames);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.setEnabled(false);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(200, 200, 200));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        scoresPanel.add(scrollPane, BorderLayout.CENTER);
        
        if (scores.isEmpty()) {
            JLabel noScoresLabel = new JLabel("No scores yet. Play the game to see your scores here!", JLabel.CENTER);
            noScoresLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            scoresPanel.add(noScoresLabel, BorderLayout.CENTER);
        }
        
        JPanel buttonPanel = new JPanel();
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setPreferredSize(new Dimension(100, 35));
        buttonPanel.add(closeButton);
        
        add(titlePanel, BorderLayout.NORTH);
        add(scoresPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}

