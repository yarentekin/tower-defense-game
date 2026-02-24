package models;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Tower {
    private static BufferedImage basicTowerImage = null;
    private static boolean basicImageLoaded = false;
    private static BufferedImage advancedTowerImage = null;
    private static boolean advancedImageLoaded = false;
    private static BufferedImage sniperTowerImage = null;
    private static boolean sniperImageLoaded = false;
    private static BufferedImage airplaneTowerImage = null;
    private static boolean airplaneImageLoaded = false;
    private double x, y;
    private String type;
    private int cost;
    private int damage;
    private int range;
    private double fireRate;
    private long lastShotTime;
    private int health;
    private int maxHealth;
    private boolean destroyed;
    
    private Path path;
    private double pathProgress;
    private double moveSpeed;
    private boolean isMoving;
    
    public Tower(int x, int y, String type, int cost) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.cost = cost;
        this.lastShotTime = System.currentTimeMillis();
        this.destroyed = false;
        this.isMoving = false;
        this.pathProgress = 0;
        this.moveSpeed = 0;
        
        if (type.equals("Basic") && !basicImageLoaded) {
            loadBasicTowerImage();
        }
        if (type.equals("Advanced") && !advancedImageLoaded) {
            loadAdvancedTowerImage();
        }
        if (type.equals("Sniper") && !sniperImageLoaded) {
            loadSniperTowerImage();
        }
        if (type.equals("Airplane") && !airplaneImageLoaded) {
            loadAirplaneTowerImage();
        }
        
        switch (type) {
            case "Basic":
                this.damage = 20;
                this.range = 100;
                this.fireRate = 1.0;
                this.maxHealth = 100;
                this.health = maxHealth;
                if (cost == 0) this.cost = 100;
                break;
            case "Advanced":
                this.damage = 40;
                this.range = 150;
                this.fireRate = 1.5;
                this.maxHealth = 150;
                this.health = maxHealth;
                if (cost == 0) this.cost = 200;
                break;
            case "Sniper":
                this.damage = 80;
                this.range = 250;
                this.fireRate = 0.5;
                this.maxHealth = 80;
                this.health = maxHealth;
                if (cost == 0) this.cost = 300;
                break;
            case "Airplane":
                this.damage = 60;
                this.range = 200;
                this.fireRate = 1.2;
                this.maxHealth = 120;
                this.health = maxHealth;
                this.isMoving = true;
                this.moveSpeed = 2.0;
                if (cost == 0) this.cost = 400;
                break;
            default:
                this.damage = 20;
                this.range = 100;
                this.fireRate = 1.0;
                this.maxHealth = 100;
                this.health = maxHealth;
                if (cost == 0) this.cost = 100;
        }
    }
    
    public void update() {
        if (isMoving && path != null) {
            pathProgress += moveSpeed;
            Point pos = path.getPositionAtProgress(pathProgress);
            x = pos.x;
            y = pos.y;
            
            if (pathProgress >= path.getTotalLength()) {
                pathProgress = 0;
            }
        }
    }
    
    public void setPath(Path path) {
        this.path = path;
        if (isMoving && path != null) {
            Point startPos = path.getPositionAtProgress(0);
            this.x = startPos.x;
            this.y = startPos.y;
            this.pathProgress = 0;
        }
    }
    
    public boolean canShoot() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - lastShotTime) >= (1000.0 / fireRate);
    }
    
    public Bullet shoot(Enemy target) {
        if (canShoot()) {
            lastShotTime = System.currentTimeMillis();
            return new Bullet(x, y, target, damage);
        }
        return null;
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            destroyed = true;
        }
    }
    
    private static void loadBasicTowerImage() {
        File imageFile = new File("resources/images/tower_basic.png");
        
        if (imageFile.exists()) {
            try {
                basicTowerImage = ImageIO.read(imageFile);
                basicImageLoaded = true;
                System.out.println("Loaded tower_basic.png successfully");
                return;
            } catch (IOException e) {
                System.out.println("Could not load tower_basic.png: " + e.getMessage());
            }
        } else {
            System.out.println("tower_basic.png not found at: " + imageFile.getAbsolutePath());
            System.out.println("Please place tower_basic.png in resources/images/ directory");
        }
        
        basicTowerImage = generateBasicTowerIcon();
        basicImageLoaded = true;
    }
    
    private static void loadAdvancedTowerImage() {
        File imageFile = new File("resources/images/advanced_tower.png");
        
        if (imageFile.exists()) {
            try {
                advancedTowerImage = ImageIO.read(imageFile);
                advancedImageLoaded = true;
                System.out.println("Loaded advanced_tower.png successfully");
                return;
            } catch (IOException e) {
                System.out.println("Could not load advanced_tower.png: " + e.getMessage());
            }
        } else {
            System.out.println("advanced_tower.png not found at: " + imageFile.getAbsolutePath());
            System.out.println("Please place advanced_tower.png in resources/images/ directory");
        }
        
        advancedImageLoaded = true;
    }
    
    private static void loadSniperTowerImage() {
        File imageFile = new File("resources/images/sniper.png");
        
        if (imageFile.exists()) {
            try {
                sniperTowerImage = ImageIO.read(imageFile);
                sniperImageLoaded = true;
                System.out.println("Loaded sniper.png successfully");
                return;
            } catch (IOException e) {
                System.out.println("Could not load sniper.png: " + e.getMessage());
            }
        } else {
            System.out.println("sniper.png not found at: " + imageFile.getAbsolutePath());
            System.out.println("Please place sniper.png in resources/images/ directory");
        }
        
        sniperImageLoaded = true;
    }
    
    private static void loadAirplaneTowerImage() {
        File imageFile = new File("resources/images/airplane.png");
        
        if (imageFile.exists()) {
            try {
                airplaneTowerImage = ImageIO.read(imageFile);
                airplaneImageLoaded = true;
                System.out.println("Loaded airplane.png successfully");
                return;
            } catch (IOException e) {
                System.out.println("Could not load airplane.png: " + e.getMessage());
            }
        } else {
            System.out.println("airplane.png not found at: " + imageFile.getAbsolutePath());
            System.out.println("Please place airplane.png in resources/images/ directory");
        }
        
        airplaneImageLoaded = true;
    }
    
    private static BufferedImage generateBasicTowerIcon() {
        int size = 32;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
        
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, size, size);
        
        Color lightGray = new Color(180, 180, 180);
        Color darkGray = new Color(100, 100, 100);
        
        g2d.setColor(lightGray);
        g2d.fillRoundRect(7, 2, 7, 8, 2, 2);
        
        g2d.fillRoundRect(18, 2, 7, 8, 2, 2);
        
        g2d.setColor(Color.BLACK);
        g2d.fillRect(15, 2, 2, 8);
        
        g2d.setColor(lightGray);
        g2d.fillRect(5, 10, 22, 14);
        
        g2d.setColor(darkGray);
        g2d.fillRect(5, 15, 22, 1);
        g2d.fillRect(5, 19, 22, 1);
        
        g2d.setColor(lightGray);
        int[] bottomX = {7, 25, 23, 9};
        int[] bottomY = {24, 24, 30, 30};
        g2d.fillPolygon(bottomX, bottomY, 4);
        
        g2d.setColor(darkGray);
        g2d.fillRect(15, 26, 2, 4);
        
        g2d.setColor(darkGray);
        g2d.setStroke(new BasicStroke(1));
        
        g2d.fillRect(7, 2, 7, 1);
        g2d.fillRect(18, 2, 7, 1);
        
        for (int y = 2; y < 10; y++) {
            g2d.fillRect(7, y, 1, 1);
            g2d.fillRect(13, y, 1, 1);
            g2d.fillRect(18, y, 1, 1);
            g2d.fillRect(24, y, 1, 1);
        }
        
        for (int x = 5; x < 27; x++) {
            g2d.fillRect(x, 10, 1, 1);
            g2d.fillRect(x, 23, 1, 1);
        }
        for (int y = 10; y < 24; y++) {
            g2d.fillRect(5, y, 1, 1);
            g2d.fillRect(26, y, 1, 1);
        }
        
        g2d.fillRect(7, 24, 18, 1);
        g2d.fillRect(9, 30, 14, 1);
        g2d.fillRect(7, 24, 1, 6);
        g2d.fillRect(25, 24, 1, 6);
        
        g2d.dispose();
        return img;
    }
    
    public void render(Graphics2D g) {
        if (destroyed) return;
        
        int renderX = (int) x;
        int renderY = (int) y;
        
        if (type.equals("Airplane")) {
            if (airplaneTowerImage != null) {
                int iconSize = 60;
                g.drawImage(airplaneTowerImage, renderX - iconSize/2, renderY - iconSize/2, 
                           iconSize, iconSize, null);
            } else {
                g.setColor(Color.CYAN);
                int[] xPoints = {renderX, renderX - 22, renderX + 22};
                int[] yPoints = {renderY - 15, renderY + 15, renderY + 15};
                g.fillPolygon(xPoints, yPoints, 3);
            }
            
            double healthPercent = (double) health / maxHealth;
            g.setColor(Color.RED);
            g.fillRect(renderX - 30, renderY - 40, 60, 6);
            g.setColor(Color.GREEN);
            g.fillRect(renderX - 30, renderY - 40, (int)(60 * healthPercent), 6);
            return;
        }
        
        if (type.equals("Basic") && basicTowerImage != null) {
            int iconSize = 60;
            g.drawImage(basicTowerImage, renderX - iconSize/2, renderY - iconSize/2, 
                       iconSize, iconSize, null);
        } else if (type.equals("Advanced") && advancedTowerImage != null) {
            int iconSize = 60;
            g.drawImage(advancedTowerImage, renderX - iconSize/2, renderY - iconSize/2, 
                       iconSize, iconSize, null);
        } else if (type.equals("Sniper") && sniperTowerImage != null) {
            int iconSize = 60;
            g.drawImage(sniperTowerImage, renderX - iconSize/2, renderY - iconSize/2, 
                       iconSize, iconSize, null);
        } else {
            g.setColor(new Color(100, 100, 100));
            g.fillOval(renderX - 30, renderY - 30, 60, 60);
            
            switch (type) {
                case "Basic":
                    g.setColor(Color.BLUE);
                    break;
                case "Advanced":
                    g.setColor(Color.ORANGE);
                    break;
                case "Sniper":
                    g.setColor(Color.RED);
                    break;
            }
            g.fillOval(renderX - 22, renderY - 22, 44, 44);
        }
        
        double healthPercent = (double) health / maxHealth;
        g.setColor(Color.RED);
        g.fillRect(renderX - 30, renderY - 40, 60, 6);
        g.setColor(Color.GREEN);
        g.fillRect(renderX - 30, renderY - 40, (int)(60 * healthPercent), 6);
    }
    
    public int getX() { return (int) x; }
    public int getY() { return (int) y; }
    public double getDoubleX() { return x; }
    public double getDoubleY() { return y; }
    public boolean isMoving() { return isMoving; }
    public String getType() { return type; }
    public int getCost() { return cost; }
    public int getDamage() { return damage; }
    public int getRange() { return range; }
    public int getHealth() { return health; }
    public boolean isDestroyed() { return destroyed; }
}

