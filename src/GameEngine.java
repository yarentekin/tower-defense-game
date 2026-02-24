import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import models.Tower;
import models.Enemy;
import models.Bullet;
import models.Path;
import models.Tree;
import models.Rock;
import utils.FileManager;
import utils.ScoreCalculator;

public class GameEngine {
    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private String currentUser;
    private Timer gameTimer;
    private Timer enemySpawnTimer;
    
    private int funds = 1000;
    private int baseHealth = 100;
    private int currentLevel = 1;
    private int enemiesDefeated = 0;
    private int moneySpent = 0;
    
    private List<Tower> towers;
    private List<Enemy> enemies;
    private List<Bullet> bullets;
    private List<Tree> trees;
    private List<Rock> rocks;
    private Tower selectedTowerType = null;
    private int previewX = 0;
    private int previewY = 0;
    private boolean isSellMode = false;
    private boolean isPaused = false;
    private boolean gameEnded = false;
    
    private int waveNumber = 1;
    private int enemiesInWave = 0;
    private int enemiesSpawnedThisWave = 0;
    private boolean waveInProgress = false;
    
    private Path path;
    private String difficulty;
    
    private String waveMessage = null;
    private long waveMessageStartTime = 0;
    private static final long WAVE_MESSAGE_DURATION = 2000;
    
    private FileManager fileManager;
    private ScoreCalculator scoreCalculator;
    
    public GameEngine(GameWindow gameWindow, String currentUser, String difficulty) {
        this.gameWindow = gameWindow;
        this.currentUser = currentUser;
        this.difficulty = difficulty;
        this.towers = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.trees = new ArrayList<>();
        this.rocks = new ArrayList<>();
        this.fileManager = new FileManager();
        this.scoreCalculator = new ScoreCalculator();
        this.path = new Path(difficulty);
        
        generateTrees();
        generateRocks();
        
        switch (difficulty) {
            case "Easy":
                this.funds = 1500;
                this.baseHealth = 150;
                break;
            case "Hard":
                this.funds = 700;
                this.baseHealth = 75;
                break;
            default:
                this.funds = 1000;
                this.baseHealth = 100;
                break;
        }
        
        initGameLoop();
    }
    
    private void initGameLoop() {
        gameTimer = new Timer(16, e -> {
            if (!isPaused && !gameEnded) {
                update();
                if (gamePanel != null) {
                    gamePanel.repaint();
                }
            }
        });
        
        enemySpawnTimer = new Timer(2000 - (currentLevel * 200), e -> {
            if (!isPaused && !gameEnded) {
                spawnEnemy();
            }
        });
    }
    
    public void start() {
        gameTimer.start();
        startNewWave();
    }
    
    public void setPaused(boolean paused) {
        this.isPaused = paused;
    }
    
    public void setGamePanel(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }
    
    private void update() {
        Iterator<Enemy> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()) {
            Enemy enemy = enemyIterator.next();
            enemy.update();
            
            if (enemy.hasReachedEnd()) {
                baseHealth -= enemy.getDamage();
                enemyIterator.remove();
                
                if (baseHealth <= 0) {
                    baseHealth = 0;
                    endGame(false);
                }
            }
            
            if (enemy.isDead()) {
                enemiesDefeated++;
                funds += enemy.getReward();
                enemyIterator.remove();
            }
        }
        
        for (Tower tower : towers) {
            if (tower.isDestroyed()) continue;
            
            tower.update();
            
            Enemy target = findNearestEnemy(tower);
            
            if (target != null && tower.canShoot()) {
                Bullet bullet = tower.shoot(target);
                if (bullet != null) {
                    bullets.add(bullet);
                }
            }
        }
        
        Iterator<Bullet> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Bullet bullet = bulletIterator.next();
            bullet.update();
            
            if (bullet.hasHitTarget() || bullet.isOutOfBounds()) {
                bulletIterator.remove();
            }
        }
        
        gameWindow.updateUI(funds, baseHealth, enemiesDefeated, waveNumber);
        
        if (waveInProgress && enemies.isEmpty() && enemiesSpawnedThisWave >= enemiesInWave) {
            waveInProgress = false;
            waveNumber++;
            startNewWave();
        }
        
        if (waveMessage != null) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - waveMessageStartTime > WAVE_MESSAGE_DURATION) {
                waveMessage = null;
            }
        }
    }
    
    private Enemy findNearestEnemy(Tower tower) {
        Enemy nearest = null;
        double minDistance = tower.getRange();
        
        for (Enemy enemy : enemies) {
            double distance = Math.sqrt(
                Math.pow(enemy.getX() - tower.getDoubleX(), 2) + 
                Math.pow(enemy.getY() - tower.getDoubleY(), 2)
            );
            
            if (distance < minDistance) {
                minDistance = distance;
                nearest = enemy;
            }
        }
        
        return nearest;
    }
    
    private void spawnEnemy() {
        if (!waveInProgress) return;
        if (enemiesSpawnedThisWave >= enemiesInWave) return;
        
        int baseHealth = 50;
        int baseSpeed = 1;
        int baseReward = 10;
        
        switch (difficulty) {
            case "Easy":
                baseHealth = 40;
                baseSpeed = 1;
                baseReward = 15;
                break;
            case "Hard":
                baseHealth = 70;
                baseSpeed = 2;
                baseReward = 8;
                break;
        }
        
        int health = baseHealth + (currentLevel * 20) + (waveNumber * 10);
        int speed = baseSpeed + (currentLevel / 2) + (waveNumber / 5);
        int reward = baseReward + (currentLevel * 5);
        
        Enemy enemy = new Enemy(path, health, speed, reward);
        enemies.add(enemy);
        enemiesSpawnedThisWave++;
    }
    
    private void startNewWave() {
        waveInProgress = true;
        enemiesSpawnedThisWave = 0;
        
        int baseEnemies = 5;
        switch (difficulty) {
            case "Easy":
                baseEnemies = 4;
                break;
            case "Hard":
                baseEnemies = 7;
                break;
        }
        enemiesInWave = baseEnemies + (waveNumber * 2);
        
        waveMessage = "Wave " + waveNumber;
        waveMessageStartTime = System.currentTimeMillis();
        
        int baseDelay = 2000 - (currentLevel * 200);
        int difficultyModifier = 0;
        switch (difficulty) {
            case "Easy":
                difficultyModifier = 300;
                break;
            case "Hard":
                difficultyModifier = -200;
                break;
        }
        int waveDelay = Math.max(500, baseDelay - (waveNumber * 100) + difficultyModifier);
        enemySpawnTimer.setDelay(waveDelay);
        enemySpawnTimer.restart();
    }
    
    public void handleMouseClick(int x, int y) {
        if (isSellMode) {
            Tower towerToSell = findTowerAt(x, y);
            if (towerToSell != null) {
                funds += towerToSell.getCost() / 2;
                towers.remove(towerToSell);
                isSellMode = false;
            }
        } else if (selectedTowerType != null) {
            String towerType = selectedTowerType.getType();
            
            if (funds < selectedTowerType.getCost()) {
                JOptionPane.showMessageDialog(gameWindow, 
                    "Not enough funds!", 
                    "Insufficient Funds", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (towerType.equals("Airplane")) {
                Tower newTower = new Tower(0, 0, towerType, selectedTowerType.getCost());
                newTower.setPath(path);
                funds -= newTower.getCost();
                moneySpent += newTower.getCost();
                towers.add(newTower);
                selectedTowerType = null;
                isSellMode = false;
                if (gamePanel != null) {
                    gamePanel.repaint();
                }
                return;
            } else if (canPlaceTower(x, y)) {
                Tower newTower = new Tower(x, y, towerType, selectedTowerType.getCost());
                funds -= newTower.getCost();
                moneySpent += newTower.getCost();
                towers.add(newTower);
                selectedTowerType = null;
            } else {
                JOptionPane.showMessageDialog(gameWindow, 
                    "Cannot place tower here! Tower must be placed off the path.", 
                    "Invalid Placement", 
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    public void handleMouseMove(int x, int y) {
        if (selectedTowerType != null) {
            previewX = x;
            previewY = y;
            if (gamePanel != null) {
                gamePanel.repaint();
            }
        }
    }
    
    private boolean canPlaceTower(int x, int y) {
        if (path.isOnPath(x, y)) {
            return false;
        }
        
        for (Tower tower : towers) {
            double distance = Math.sqrt(
                Math.pow(tower.getX() - x, 2) + 
                Math.pow(tower.getY() - y, 2)
            );
            if (distance < 50) {
                return false;
            }
        }
        return true;
    }
    
    private Tower findTowerAt(int x, int y) {
        for (Tower tower : towers) {
            double distance = Math.sqrt(
                Math.pow(tower.getX() - x, 2) + 
                Math.pow(tower.getY() - y, 2)
            );
            if (distance < 25) {
                return tower;
            }
        }
        return null;
    }
    
    public void selectTowerType(String towerType) {
        if (selectedTowerType != null && selectedTowerType.getType().equals(towerType)) {
            selectedTowerType = null;
            isSellMode = false;
            if (gamePanel != null) {
                gamePanel.repaint();
            }
            return;
        }
        
        int cost = 0;
        switch (towerType) {
            case "Basic": cost = 100; break;
            case "Advanced": cost = 200; break;
            case "Sniper": cost = 300; break;
            case "Airplane": cost = 400; break;
        }
        selectedTowerType = new Tower(0, 0, towerType, cost);
        isSellMode = false;
    }
    
    public void setSellMode(boolean sellMode) {
        this.isSellMode = sellMode;
        selectedTowerType = null;
    }
    
    private void generateTrees() {
        Random random = new Random();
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
        Random random = new Random();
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
    
    public void render(Graphics2D g) {
        path.render(g);
        
        for (Tree tree : trees) {
            tree.render(g);
        }
        
        for (Rock rock : rocks) {
            rock.render(g);
        }
        
        for (Tower tower : towers) {
            if (!tower.isMoving()) {
                tower.render(g);
            }
        }
        
        for (Enemy enemy : enemies) {
            enemy.render(g);
        }
        
        for (Tower tower : towers) {
            if (tower.isMoving()) {
                tower.render(g);
            }
        }
        
        for (Bullet bullet : bullets) {
            bullet.render(g);
        }
        
        if (selectedTowerType != null) {
            String towerType = selectedTowerType.getType();
            
            if (towerType.equals("Airplane")) {
                g.setColor(new Color(0, 255, 0, 200));
                g.setFont(new Font("Arial", Font.BOLD, 16));
                String message = "Click anywhere to purchase Airplane ($400)";
                FontMetrics fm = g.getFontMetrics();
                int textWidth = fm.stringWidth(message);
                g.drawString(message, (1200 - textWidth) / 2, 50);
            } else {
                g.setColor(new Color(0, 255, 0, 100));
                g.fillOval(
                    previewX - selectedTowerType.getRange(),
                    previewY - selectedTowerType.getRange(),
                    selectedTowerType.getRange() * 2,
                    selectedTowerType.getRange() * 2
                );
                
                boolean canPlace = canPlaceTower(previewX, previewY);
                g.setColor(canPlace ? new Color(0, 255, 0, 150) : new Color(255, 0, 0, 150));
                g.fillOval(previewX - 20, previewY - 20, 40, 40);
            }
        }
        
        if (waveMessage != null) {
            long currentTime = System.currentTimeMillis();
            long elapsed = currentTime - waveMessageStartTime;
            
            boolean visible = (elapsed / 100) % 2 == 0;
            
            if (visible) {
                g.setFont(new Font("Arial", Font.PLAIN, 48));
                FontMetrics fm = g.getFontMetrics();
                int textWidth = fm.stringWidth(waveMessage);
                int textHeight = fm.getHeight();
                
                g.setColor(new Color(255, 255, 255, 180));
                g.drawString(waveMessage, (1200 - textWidth) / 2, 400 - textHeight / 2);
            }
        }
    }
    
    public void endGame(boolean won) {
        gameEnded = true;
        gameTimer.stop();
        enemySpawnTimer.stop();
        
        int finalScore = scoreCalculator.calculateScore(
            enemiesDefeated, 
            baseHealth, 
            moneySpent
        );
        
        fileManager.saveScore(currentUser, finalScore, currentLevel, won);
        gameWindow.gameEnded(won, finalScore);
    }
    
    public int getFunds() { return funds; }
    public int getBaseHealth() { return baseHealth; }
    public int getEnemiesDefeated() { return enemiesDefeated; }
    public int getWaveNumber() { return waveNumber; }
}

