import java.util.*;
class ExamScoreRanking {
    public static void main(String[] args) {
        TreeSet<Integer> scores = new TreeSet<>();
        scores.add(85);
        scores.add(90);
        scores.add(75);
        scores.add(95);
        scores.add(85);
        scores.add(80);
        System.out.println("Unique Scores: " + scores);
        System.out.println("Lowest Score: " + scores.first());
        System.out.println("Highest Score: " + scores.last());
        System.out.println("Higher than 85: " + scores.higher(85));
        System.out.println("Lower than 85: " + scores.lower(85));
        System.out.println("Descending Scores: " + scores.descendingSet());
    }
}