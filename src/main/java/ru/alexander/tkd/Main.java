package ru.alexander.tkd;

public class Main {
    public static void main(String[] args) {
        Judge judge = new Judge(1, "Судья №1");

        JudgeScore judgeScore = new JudgeScore(judge);

        judgeScore.addPoints(Corner.RED, 2);
        judgeScore.addPoints(Corner.BLUE, 1);
        judgeScore.addPoints(Corner.RED, 3);

        System.out.println("Судья: " + judgeScore.getJudge().getName());
        System.out.println("Красный: " + judgeScore.getRedScore());
        System.out.println("Синий: " + judgeScore.getBlueScore());
    }
}