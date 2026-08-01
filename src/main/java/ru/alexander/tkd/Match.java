package ru.alexander.tkd;

import java.util.List;

public class Match {
    private Athlete redAthlete;
    private Athlete blueAthlete;
    private List<JudgeScore> judgeScores;

    public Match(
            Athlete redAthlete,
            Athlete blueAthlete,
            List<JudgeScore> judgeScores
    ) {
        this.redAthlete = redAthlete;
        this.blueAthlete = blueAthlete;
        this.judgeScores = judgeScores;
    }

    public Athlete getRedAthlete() {
        return redAthlete;
    }

    public Athlete getBlueAthlete() {
        return blueAthlete;
    }

    public int getTotalRedScore() {
        int totalScore = 0;

        for (JudgeScore judgeScore : judgeScores) {
            totalScore += judgeScore.getRedScore();
        }

        return totalScore;
    }
}