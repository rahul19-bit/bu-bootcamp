import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class GradeAnalyzerTest {

    @Test
    void testAverageWithMultipleScores() {
        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(80);
        scores.add(90);
        scores.add(100);

        assertEquals(90.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testAverageSingleScore() {
        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(50);

        assertEquals(50.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testAverageEmptyList() {
        ArrayList<Integer> scores = new ArrayList<>();

        assertEquals(0.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testAverageAllHundreds() {
        ArrayList<Integer> scores =
                new ArrayList<>();

        scores.add(100);
        scores.add(100);
        scores.add(100);

        assertEquals(100.0,
                GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void testAverageAllZeros() {
        ArrayList<Integer> scores =
                new ArrayList<>();

        scores.add(0);
        scores.add(0);
        scores.add(0);

        assertEquals(0.0,
                GradeAnalyzer.calculateAverage(scores));
    }
    @Test
    void testAverageTenScores() {
        ArrayList<Integer> scores = new ArrayList<>();

        for (int score = 10; score <= 100; score += 10) {
            scores.add(score);
        }

        assertEquals(55.0, GradeAnalyzer.calculateAverage(scores), 0.0001);
    }
}