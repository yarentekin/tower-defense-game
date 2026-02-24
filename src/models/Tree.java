package models;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Tree {
    private int x, y;
    private static BufferedImage treeImage = null;
    private static boolean imageLoaded = false;
    
    public Tree(int x, int y) {
        this.x = x;
        this.y = y;
        
        if (!imageLoaded) {
            loadTreeImage();
        }
    }
    
    private static void loadTreeImage() {
        File imageFile = new File("resources/images/tree.png");
        
        if (imageFile.exists()) {
            try {
                treeImage = ImageIO.read(imageFile);
                imageLoaded = true;
                System.out.println("Loaded tree.png successfully");
            } catch (IOException e) {
                System.out.println("Could not load tree.png: " + e.getMessage());
            }
        } else {
            System.out.println("tree.png not found at: " + imageFile.getAbsolutePath());
        }
        
        imageLoaded = true;
    }
    
    public void render(Graphics2D g) {
        if (treeImage != null) {
            int treeSize = 40;
            g.drawImage(treeImage, x - treeSize/2, y - treeSize/2, 
                       treeSize, treeSize, null);
        } else {
            g.setColor(new Color(34, 139, 34));
            g.fillOval(x - 15, y - 15, 30, 30);
        }
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    public static BufferedImage getTreeImage() { return treeImage; }
}

