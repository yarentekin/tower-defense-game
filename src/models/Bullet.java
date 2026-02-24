package models;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Bullet {
    private double x, y;
    private Enemy target;
    private int damage;
    private double speed = 10;
    private boolean hit = false;
    private int lifetime = 0;
    private static final int MAX_LIFETIME = 300;
    private static BufferedImage bulletImage = null;
    
    static {
        loadBulletImage();
    }
    
    public Bullet(double startX, double startY, Enemy target, int damage) {
        this.x = startX;
        this.y = startY;
        this.target = target;
        this.damage = damage;
    }
    
    public Bullet(int startX, int startY, Enemy target, int damage) {
        this((double)startX, (double)startY, target, damage);
    }
    
    private static void loadBulletImage() {
        File imageFile = new File("resources/images/bullet.png");
        
        if (imageFile.exists()) {
            try {
                bulletImage = ImageIO.read(imageFile);
                System.out.println("Loaded bullet.png successfully");
            } catch (IOException e) {
                System.out.println("Could not load bullet.png: " + e.getMessage());
            }
        } else {
            System.out.println("bullet.png not found at: " + imageFile.getAbsolutePath());
        }
    }
    
    public void update() {
        if (hit) return;
        
        lifetime++;
        if (lifetime > MAX_LIFETIME) {
            hit = true;
            return;
        }
        
        if (target == null || target.isDead()) {
            hit = true;
            return;
        }
        
        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        if (distance < speed) {
            target.takeDamage(damage);
            hit = true;
        } else {
            x += (dx / distance) * speed;
            y += (dy / distance) * speed;
        }
    }
    
    public void render(Graphics2D g) {
        if (hit) return;
        
        int renderX = (int) x;
        int renderY = (int) y;
        
        if (bulletImage != null) {
            int bulletSize = 20;
            g.drawImage(bulletImage, renderX - bulletSize/2, renderY - bulletSize/2, 
                       bulletSize, bulletSize, null);
        } else {
            g.setColor(Color.YELLOW);
            g.fillOval(renderX - 5, renderY - 5, 10, 10);
        }
    }
    
    public boolean hasHitTarget() { return hit; }
    public boolean isOutOfBounds() {
        return x < 0 || x > 1200 || y < 0 || y > 800;
    }
}

