import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import models.Path;
import models.Tree;
import models.Rock;

public class MenuBackgroundPanel extends JPanel {
    private Image grassImage;
    private Path path;
    private List<Tree> trees;
    private List<Rock> rocks;
    private BufferedImage roadImage;
    
    public MenuBackgroundPanel() {
        trees = new ArrayList<>();
        rocks = new ArrayList<>();
        
        loadOrGenerateGrassImage();
        
        loadRoadImage();
        
        path = new Path("Hard");
        
        generateTrees();
        generateRocks();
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
    
    private void loadRoadImage() {
        File roadFile = new File("resources/images/road.png");
        if (roadFile.exists()) {
            try {
                roadImage = ImageIO.read(roadFile);
                System.out.println("Loaded road.png successfully for menu");
            } catch (IOException e) {
                System.out.println("Could not load road.png: " + e.getMessage());
            }
        }
    }
    
    private void generateTrees() {
        Random random = new Random(12345);
        int numTrees = 30;
        
        for (int i = 0; i < numTrees; i++) {
            int attempts = 0;
            boolean placed = false;
            
            while (!placed && attempts < 50) {
                int x = random.nextInt(1200);
                int y = random.nextInt(800);
                
                if (!path.isOnPath(x, y)) {
                    boolean tooClose = false;
                    for (Tree tree : trees) {
                        double distance = Math.sqrt(
                            Math.pow(tree.getX() - x, 2) + 
                            Math.pow(tree.getY() - y, 2)
                        );
                        if (distance < 60) {
                            tooClose = true;
                            break;
                        }
                    }
                    
                    if (!tooClose) {
                        trees.add(new Tree(x, y));
                        placed = true;
                    }
                }
                attempts++;
            }
        }
    }
    
    private void generateRocks() {
        Random random = new Random(54321);
        int numRocks = 25;
        
        for (int i = 0; i < numRocks; i++) {
            int attempts = 0;
            boolean placed = false;
            
            while (!placed && attempts < 50) {
                int x = random.nextInt(1200);
                int y = random.nextInt(800);
                
                if (!path.isOnPath(x, y)) {
                    boolean tooCloseToTree = false;
                    for (Tree tree : trees) {
                        double distance = Math.sqrt(
                            Math.pow(tree.getX() - x, 2) + 
                            Math.pow(tree.getY() - y, 2)
                        );
                        if (distance < 50) {
                            tooCloseToTree = true;
                            break;
                        }
                    }
                    
                    boolean tooCloseToRock = false;
                    if (!tooCloseToTree) {
                        for (Rock rock : rocks) {
                            double distance = Math.sqrt(
                                Math.pow(rock.getX() - x, 2) + 
                                Math.pow(rock.getY() - y, 2)
                            );
                            if (distance < 40) {
                                tooCloseToRock = true;
                                break;
                            }
                        }
                    }
                    
                    if (!tooCloseToTree && !tooCloseToRock) {
                        rocks.add(new Rock(x, y));
                        placed = true;
                    }
                }
                attempts++;
            }
        }
    }
    
    private void renderPath(Graphics2D g) {
        if (roadImage != null) {
            List<java.awt.Point> pathPoints = path.getPathPoints();
            if (pathPoints == null || pathPoints.size() < 2) {
                path.render(g);
                return;
            }
            
            int roadWidth = 60;
            
            for (int i = 0; i < pathPoints.size() - 1; i++) {
                java.awt.Point p1 = pathPoints.get(i);
                java.awt.Point p2 = pathPoints.get(i + 1);
                
                double angle = Math.atan2(p2.y - p1.y, p2.x - p1.x);
                double length = Math.sqrt(
                    Math.pow(p2.x - p1.x, 2) + 
                    Math.pow(p2.y - p1.y, 2)
                );
                
                AffineTransform oldTransform = g.getTransform();
                AffineTransform transform = new AffineTransform();
                transform.translate(p1.x, p1.y);
                transform.rotate(angle);
                g.setTransform(transform);
                
                int imgWidth = roadImage.getWidth();
                int imgHeight = roadImage.getHeight();
                if (imgWidth > 0 && imgHeight > 0) {
                    int segments = (int)(length / imgWidth) + 1;
                    
                    for (int j = 0; j < segments; j++) {
                        int drawWidth = (int)Math.min(imgWidth, length - j * imgWidth);
                        if (drawWidth > 0) {
                            g.drawImage(roadImage, j * imgWidth, -roadWidth/2, 
                                       drawWidth, roadWidth, null);
                        }
                    }
                }
                
                g.setTransform(oldTransform);
            }
        } else {
            path.render(g);
        }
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
            
            if (imgWidth > 0 && imgHeight > 0) {
                for (int x = 0; x < width; x += imgWidth) {
                    for (int y = 0; y < height; y += imgHeight) {
                        g2d.drawImage(grassImage, x, y, this);
                    }
                }
            }
        }
        
        renderPath(g2d);
        
        for (Tree tree : trees) {
            tree.render(g2d);
        }
        
        for (Rock rock : rocks) {
            rock.render(g2d);
        }
    }
}

