package ru.alexander.tkd;

public class JudgeScore {
    private Judge judge;
    private int redScore;
    private int blueScore;

    public JudgeScore(Judge judge) {
        this.judge = judge;
    }

    public void addPoints(Corner corner, int points) {
        // Реализуй самостоятельно:
        // 1. Если points <= 0 — ничего не начислять или выбросить ошибку.
        // 2. Если corner == RED — увеличить redScore.
        // 3. Если corner == BLUE — увеличить blueScore.

        if (points <= 0) {
            throw new IllegalArgumentException("Количество очков должно быть больше нуля");
        }

        switch (corner) {
            case RED -> redScore += points;
            case BLUE -> blueScore += points;
        }
    }

    public Judge getJudge() {
        return judge;
    }

    public int getRedScore() {
        return redScore;
    }

    public int getBlueScore() {
        return blueScore;
    }
}