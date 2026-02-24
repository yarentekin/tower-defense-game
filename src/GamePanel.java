import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.Random;

public class GamePanel extends JPanel {
    private GameEngine gameEngine;
    private Image grassImage;
    
    public GamePanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setFocusable(true);
        setEnabled(true);
        
        loadOrGenerateGrassImage();
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                requestFocus();
                gameEngine.handleMouseClick(e.getX(), e.getY());
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocus();
                gameEngine.handleMouseClick(e.getX(), e.getY());
            }
        });
        
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                requestFocus();
                gameEngine.handleMouseMove(e.getX(), e.getY());
            }
        });
    }
    
    private void loadOrGenerateGrassImage() {
        File grassFile = new File("resources/images/grass.png");
        
        if (grassFile.exists()) {
            try {
                grassImage = ImageIO.read(grassFile);
                return;
            } catch (IOException e) {
                System.out.println("Could not load grass.png, generating new one: " + e.getMessage());
            }
        }
        
        BufferedImage img = generateGrassPattern();
        
        try {
            grassFile.getParentFile().mkdirs();
            ImageIO.write(img, "png", grassFile);
            System.out.println("Grass pattern saved to: " + grassFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save grass.png: " + e.getMessage());
        }
        
        grassImage = img;
    }
    
    private BufferedImage generateGrassPattern() {
        int tileSize = 300;
        BufferedImage img = new BufferedImage(tileSize, tileSize, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Color baseGreen = new Color(76, 175, 80);
        g2d.setColor(baseGreen);
        g2d.fillRect(0, 0, tileSize, tileSize);
        
        Color triangleGreen = new Color(56, 142, 60, 150);
        
        Random random = new Random(42);
        
        for (int i = 0; i < 50; i++) {
            int x = random.nextInt(tileSize);
            int y = random.nextInt(tileSize);
            int size = 5 + random.nextInt(40);
            double angle = random.nextDouble() * Math.PI * 2;
            
            g2d.setColor(triangleGreen);
            
            int[] xPoints = new int[3];
            int[] yPoints = new int[3];
            
            for (int j = 0; j < 3; j++) {
                double triangleAngle = angle + (j * 2 * Math.PI / 3);
                xPoints[j] = x + (int)(size * Math.cos(triangleAngle));
                yPoints[j] = y + (int)(size * Math.sin(triangleAngle));
            }
            
            g2d.fillPolygon(xPoints, yPoints, 3);
        }
        
        g2d.dispose();
        return img;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (grassImage != null) {
            int width = getWidth();
            int height = getHeight();
            int imgWidth = grassImage.getWidth(this);
            int imgHeight = grassImage.getHeight(this);
            
            for (int x = 0; x < width; x += imgWidth) {
                for (int y = 0; y < height; y += imgHeight) {
                    g2d.drawImage(grassImage, x, y, this);
                }
            }
        }
        
        gameEngine.render(g2d);
    }
}

