package ru.alexander.tkd;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Athlete redAthlete = new Athlete("Александр");
        Athlete blueAthlete = new Athlete("Иван");

        JudgeScore score1 = new JudgeScore(new Judge(1, "Судья №1"));
        JudgeScore score2 = new JudgeScore(new Judge(2, "Судья №2"));
        JudgeScore score3 = new JudgeScore(new Judge(3, "Судья №3"));
        JudgeScore score4 = new JudgeScore(new Judge(4, "Судья №4"));
        JudgeScore score5 = new JudgeScore(new Judge(5, "Судья №5"));

        score1.addPoints(Corner.RED, 2);
        score2.addPoints(Corner.RED, 1);
        score3.addPoints(Corner.RED, 3);
        score4.addPoints(Corner.RED, 2);
        score5.addPoints(Corner.RED, 1);

        List<JudgeScore> judgeScores = List.of(
                score1,
                score2,
                score3,
                score4,
                score5
        );

        Match match = new Match(
                redAthlete,
                blueAthlete,
                judgeScores
        );

        System.out.println("Красный угол: " + match.getRedAthlete().getName());
        System.out.println("Общий счёт красного: " + match.getTotalRedScore());
    }
}