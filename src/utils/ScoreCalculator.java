package utils;

public class ScoreCalculator {
    public int calculateScore(int enemiesDefeated, int remainingHealth, int moneySpent) {
        int score = (enemiesDefeated * 20) + remainingHealth + moneySpent;
        return score;
    }
}

