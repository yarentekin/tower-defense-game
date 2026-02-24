package models;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Path {
    private List<Point> pathPoints;
    private double totalLength;
    private String difficulty;
    
    public Path(String difficulty) {
        this.difficulty = difficulty;
        pathPoints = new ArrayList<>();
        createZigzagPath();
        calculateTotalLength();
    }
    
    private void createZigzagPath() {
        switch (difficulty) {
            case "Easy":
                createEasyPath();
                break;
            case "Hard":
                createHardPath();
                break;
            default:
                createMediumPath();
                break;
        }
    }
    
    private void createEasyPath() {
        int startY = 350;
        int segmentLength = 180;
        
        pathPoints.add(new Point(0, startY));
        
        int x = 0;
        int y = startY;
        boolean goingDown = true;
        
        for (int i = 0; i < 8; i++) {
            if (i % 2 == 0) {
                x += segmentLength;
            } else {
                if (goingDown) {
                    y += 100;
                } else {
                    y -= 100;
                }
                goingDown = !goingDown;
            }
            pathPoints.add(new Point(x, y));
        }
        
        pathPoints.add(new Point(1200, y));
    }
    
    private void createMediumPath() {
        int startY = 300;
        int segmentLength = 150;
        
        pathPoints.add(new Point(0, startY));
        
        int x = 0;
        int y = startY;
        boolean goingDown = true;
        
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                x += segmentLength;
            } else {
                int verticalMove = goingDown ? 120 : -120;
                if (i % 3 == 0) {
                    verticalMove = (int)(verticalMove * 1.2);
                }
                y += verticalMove;
                goingDown = !goingDown;
            }
            pathPoints.add(new Point(x, y));
        }
        
        pathPoints.add(new Point(1200, y));
    }
    
    private void createHardPath() {
        int startY = 200;
        int segmentLength = 100;
        
        pathPoints.add(new Point(0, startY));
        
        int x = 0;
        int y = startY;
        boolean goingDown = true;
        
        for (int i = 0; i < 16; i++) {
            if (i % 2 == 0) {
                int horizontalMove = segmentLength;
                if (i % 4 == 0) {
                    horizontalMove = (int)(segmentLength * 1.3);
                }
                x += horizontalMove;
            } else {
                int verticalMove = goingDown ? 100 : -100;
                if (i % 3 == 0) {
                    verticalMove = (int)(verticalMove * 1.5);
                } else if (i % 5 == 0) {
                    verticalMove = (int)(verticalMove * 0.7);
                }
                y += verticalMove;
                goingDown = !goingDown;
            }
            pathPoints.add(new Point(x, y));
        }
        
        pathPoints.add(new Point(1200, y));
    }
    
    private void calculateTotalLength() {
        totalLength = 0;
        for (int i = 0; i < pathPoints.size() - 1; i++) {
            Point p1 = pathPoints.get(i);
            Point p2 = pathPoints.get(i + 1);
            totalLength += Math.sqrt(
                Math.pow(p2.x - p1.x, 2) + 
                Math.pow(p2.y - p1.y, 2)
            );
        }
    }
    
    public Point getPositionAtProgress(double progress) {
        if (progress <= 0) {
            return new Point(pathPoints.get(0));
        }
        if (progress >= totalLength) {
            return new Point(pathPoints.get(pathPoints.size() - 1));
        }
        
        double currentLength = 0;
        for (int i = 0; i < pathPoints.size() - 1; i++) {
            Point p1 = pathPoints.get(i);
            Point p2 = pathPoints.get(i + 1);
            
            double segmentLength = Math.sqrt(
                Math.pow(p2.x - p1.x, 2) + 
                Math.pow(p2.y - p1.y, 2)
            );
            
            if (currentLength + segmentLength >= progress) {
                double segmentProgress = (progress - currentLength) / segmentLength;
                int x = (int) (p1.x + (p2.x - p1.x) * segmentProgress);
                int y = (int) (p1.y + (p2.y - p1.y) * segmentProgress);
                return new Point(x, y);
            }
            
            currentLength += segmentLength;
        }
        
        return new Point(pathPoints.get(pathPoints.size() - 1));
    }
    
    public void render(Graphics2D g) {
        g.setColor(new Color(184, 115, 51));
        g.setStroke(new BasicStroke(60, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        for (int i = 0; i < pathPoints.size() - 1; i++) {
            Point p1 = pathPoints.get(i);
            Point p2 = pathPoints.get(i + 1);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
    
    public boolean isOnPath(int x, int y) {
        for (int i = 0; i < pathPoints.size() - 1; i++) {
            Point p1 = pathPoints.get(i);
            Point p2 = pathPoints.get(i + 1);
            
            double dist = distanceToSegment(x, y, p1.x, p1.y, p2.x, p2.y);
            if (dist < 35) {
                return true;
            }
        }
        return false;
    }
    
    private double distanceToSegment(int px, int py, int x1, int y1, int x2, int y2) {
        double A = px - x1;
        double B = py - y1;
        double C = x2 - x1;
        double D = y2 - y1;
        
        double dot = A * C + B * D;
        double lenSq = C * C + D * D;
        double param = -1;
        
        if (lenSq != 0) {
            param = dot / lenSq;
        }
        
        double xx, yy;
        
        if (param < 0) {
            xx = x1;
            yy = y1;
        } else if (param > 1) {
            xx = x2;
            yy = y2;
        } else {
            xx = x1 + param * C;
            yy = y1 + param * D;
        }
        
        double dx = px - xx;
        double dy = py - yy;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    public double getTotalLength() {
        return totalLength;
    }
    
    public List<Point> getPathPoints() {
        return new ArrayList<>(pathPoints);
    }
}

