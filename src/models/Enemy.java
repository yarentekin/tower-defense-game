package models;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Enemy {
    private static BufferedImage enemyImage = null;
    private static boolean imageLoaded = false;
    private double x, y;
    private int health;
    private int maxHealth;
    private int speed;
    private int reward;
    private int damage;
    private boolean dead;
    private double pathProgress = 0;
    private Path path;
    
    public Enemy(Path path, int health, int speed, int reward) {
        this.path = path;
        this.health = health;
        this.maxHealth = health;
        this.speed = speed;
        this.reward = reward;
        this.damage = 10;
        this.dead = false;
        this.pathProgress = 0;
        
        if (!imageLoaded) {
            loadEnemyImage();
        }
        
        Point startPos = path.getPositionAtProgress(0);
        this.x = startPos.x;
        this.y = startPos.y;
    }
    
    private static void loadEnemyImage() {
        File imageFile = new File("resources/images/enemy.png");
        
        if (imageFile.exists()) {
            try {
                enemyImage = ImageIO.read(imageFile);
                imageLoaded = true;
                System.out.println("Loaded enemy.png successfully");
                return;
            } catch (IOException e) {
                System.out.println("Could not load enemy.png: " + e.getMessage());
            }
        } else {
            System.out.println("enemy.png not found at: " + imageFile.getAbsolutePath());
            System.out.println("Please place enemy.png in resources/images/ directory");
        }
        
        imageLoaded = true;
    }
    
    public void update() {
        pathProgress += speed;
        Point pos = path.getPositionAtProgress(pathProgress);
        x = pos.x;
        y = pos.y;
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            dead = true;
        }
    }
    
    public boolean hasReachedEnd() {
        return pathProgress >= path.getTotalLength();
    }
    
    public void render(Graphics2D g) {
        if (dead) return;
        
        int renderX = (int) x;
        int renderY = (int) y;
        
        if (enemyImage != null) {
            int iconSize = 70;
            g.drawImage(enemyImage, renderX - iconSize/2, renderY - iconSize/2, 
                       iconSize, iconSize, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(renderX - 35, renderY - 35, 70, 70);
        }
        
        double healthPercent = (double) health / maxHealth;
        g.setColor(Color.RED);
        g.fillRect(renderX - 35, renderY - 45, 70, 7);
        g.setColor(Color.GREEN);
        g.fillRect(renderX - 35, renderY - 45, (int)(70 * healthPercent), 7);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
    public int getHealth() { return health; }
    public int getReward() { return reward; }
    public int getDamage() { return damage; }
    public boolean isDead() { return dead; }
}

