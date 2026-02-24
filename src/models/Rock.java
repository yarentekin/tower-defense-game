package models;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Rock {
    private int x, y;
    private static BufferedImage rockImage = null;
    private static boolean imageLoaded = false;
    
    public Rock(int x, int y) {
        this.x = x;
        this.y = y;
        
        if (!imageLoaded) {
            loadRockImage();
        }
    }
    
    private static void loadRockImage() {
        File imageFile = new File("resources/images/rock.png");
        
        if (imageFile.exists()) {
            try {
                rockImage = ImageIO.read(imageFile);
                imageLoaded = true;
                System.out.println("Loaded rock.png successfully");
            } catch (IOException e) {
                System.out.println("Could not load rock.png: " + e.getMessage());
            }
        } else {
            System.out.println("rock.png not found at: " + imageFile.getAbsolutePath());
        }
        
        imageLoaded = true;
    }
    
    public void render(Graphics2D g) {
        if (rockImage != null) {
            int rockSize = 30;
            g.drawImage(rockImage, x - rockSize/2, y - rockSize/2, 
                       rockSize, rockSize, null);
        } else {
            g.setColor(new Color(100, 100, 100));
            g.fillOval(x - 10, y - 10, 20, 20);
        }
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    public static BufferedImage getRockImage() { return rockImage; }
}

