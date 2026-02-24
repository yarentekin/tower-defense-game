import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class TowerSelectionBar extends JPanel {
    private GameEngine gameEngine;
    private static BufferedImage basicTowerButtonImage = null;
    private static BufferedImage advancedTowerButtonImage = null;
    private static BufferedImage sniperTowerButtonImage = null;
    private static BufferedImage airplaneTowerButtonImage = null;
    
    public TowerSelectionBar(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setLayout(new FlowLayout());
        setBackground(new Color(50, 50, 50));
        
        loadBasicTowerButtonImage();
        loadAdvancedTowerButtonImage();
        loadSniperTowerButtonImage();
        loadAirplaneTowerButtonImage();
        
        add(createTowerButton("Basic", 100, Color.BLUE));
        
        add(createTowerButton("Advanced", 200, Color.ORANGE));
        
        add(createTowerButton("Sniper", 300, Color.RED));
        
        add(createTowerButton("Airplane", 400, Color.CYAN));
        
        JButton sellButton = new JButton("Sell");
        sellButton.setPreferredSize(new Dimension(80, 60));
        sellButton.addActionListener(e -> gameEngine.setSellMode(true));
        add(sellButton);
    }
    
    private void loadBasicTowerButtonImage() {
        File imageFile = new File("resources/images/tower_basic.png");
        
        if (imageFile.exists()) {
            try {
                basicTowerButtonImage = ImageIO.read(imageFile);
            } catch (IOException e) {
                System.out.println("Could not load tower_basic.png for button: " + e.getMessage());
            }
        }
    }
    
    private void loadAdvancedTowerButtonImage() {
        File imageFile = new File("resources/images/advanced_tower.png");
        
        if (imageFile.exists()) {
            try {
                advancedTowerButtonImage = ImageIO.read(imageFile);
            } catch (IOException e) {
                System.out.println("Could not load advanced_tower.png for button: " + e.getMessage());
            }
        }
    }
    
    private void loadSniperTowerButtonImage() {
        File imageFile = new File("resources/images/sniper.png");
        
        if (imageFile.exists()) {
            try {
                sniperTowerButtonImage = ImageIO.read(imageFile);
            } catch (IOException e) {
                System.out.println("Could not load sniper.png for button: " + e.getMessage());
            }
        }
    }
    
    private void loadAirplaneTowerButtonImage() {
        File imageFile = new File("resources/images/airplane.png");
        
        if (imageFile.exists()) {
            try {
                airplaneTowerButtonImage = ImageIO.read(imageFile);
            } catch (IOException e) {
                System.out.println("Could not load airplane.png for button: " + e.getMessage());
            }
        }
    }
    
    private JButton createTowerButton(String type, int cost, Color color) {
        JButton button = new JButton();
        boolean useImage = (type.equals("Basic") && basicTowerButtonImage != null) || 
                          (type.equals("Advanced") && advancedTowerButtonImage != null) ||
                          (type.equals("Sniper") && sniperTowerButtonImage != null) ||
                          (type.equals("Airplane") && airplaneTowerButtonImage != null);
        int buttonWidth = useImage ? 100 : 80;
        int buttonHeight = useImage ? 80 : 60;
        button.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        
        if (type.equals("Basic") && basicTowerButtonImage != null) {
            button.setLayout(new BorderLayout());
            
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (basicTowerButtonImage != null) {
                        int imgSize = Math.min(getWidth() - 4, getHeight() - 20);
                        int x = (getWidth() - imgSize) / 2;
                        int y = (getHeight() - imgSize - 12) / 2;
                        g.drawImage(basicTowerButtonImage, x, y, imgSize, imgSize, this);
                    }
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(buttonWidth, buttonHeight - 15));
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 11));
            label.setBackground(new Color(0, 0, 0, 150));
            label.setOpaque(true);
            
            button.add(imagePanel, BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
            button.setBackground(new Color(60, 60, 60));
        } else if (type.equals("Advanced") && advancedTowerButtonImage != null) {
            button.setLayout(new BorderLayout());
            
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (advancedTowerButtonImage != null) {
                        int imgSize = Math.min(getWidth() - 4, getHeight() - 20);
                        int x = (getWidth() - imgSize) / 2;
                        int y = (getHeight() - imgSize - 12) / 2;
                        g.drawImage(advancedTowerButtonImage, x, y, imgSize, imgSize, this);
                    }
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(buttonWidth, buttonHeight - 15));
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 11));
            label.setBackground(new Color(0, 0, 0, 150));
            label.setOpaque(true);
            
            button.add(imagePanel, BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
            button.setBackground(new Color(60, 60, 60));
        } else if (type.equals("Sniper") && sniperTowerButtonImage != null) {
            button.setLayout(new BorderLayout());
            
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (sniperTowerButtonImage != null) {
                        int imgSize = Math.min(getWidth() - 4, getHeight() - 20);
                        int x = (getWidth() - imgSize) / 2;
                        int y = (getHeight() - imgSize - 12) / 2;
                        g.drawImage(sniperTowerButtonImage, x, y, imgSize, imgSize, this);
                    }
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(buttonWidth, buttonHeight - 15));
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 11));
            label.setBackground(new Color(0, 0, 0, 150));
            label.setOpaque(true);
            
            button.add(imagePanel, BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
            button.setBackground(new Color(60, 60, 60));
        } else if (type.equals("Sniper") && sniperTowerButtonImage != null) {
            button.setLayout(new BorderLayout());
            
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (sniperTowerButtonImage != null) {
                        int imgSize = Math.min(getWidth() - 4, getHeight() - 20);
                        int x = (getWidth() - imgSize) / 2;
                        int y = (getHeight() - imgSize - 12) / 2;
                        g.drawImage(sniperTowerButtonImage, x, y, imgSize, imgSize, this);
                    }
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(buttonWidth, buttonHeight - 15));
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 11));
            label.setBackground(new Color(0, 0, 0, 150));
            label.setOpaque(true);
            
            button.add(imagePanel, BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
            button.setBackground(new Color(60, 60, 60));
        } else if (type.equals("Airplane") && airplaneTowerButtonImage != null) {
            button.setLayout(new BorderLayout());
            
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (airplaneTowerButtonImage != null) {
                        int imgSize = Math.min(getWidth() - 4, getHeight() - 20);
                        int x = (getWidth() - imgSize) / 2;
                        int y = (getHeight() - imgSize - 12) / 2;
                        g.drawImage(airplaneTowerButtonImage, x, y, imgSize, imgSize, this);
                    }
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(buttonWidth, buttonHeight - 15));
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 11));
            label.setBackground(new Color(0, 0, 0, 150));
            label.setOpaque(true);
            
            button.add(imagePanel, BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
            button.setBackground(new Color(60, 60, 60));
        } else {
            button.setBackground(color);
            button.setBorderPainted(false);
            
            JLabel label = new JLabel("$" + cost, JLabel.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Arial", Font.BOLD, 10));
            
            button.setLayout(new BorderLayout());
            button.add(new JLabel(type, JLabel.CENTER), BorderLayout.CENTER);
            button.add(label, BorderLayout.SOUTH);
        }
        
        button.addActionListener(e -> gameEngine.selectTowerType(type));
        
        return button;
    }
}

