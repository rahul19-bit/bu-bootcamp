import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    // Tracks invalid lines so they can be reported later
    static int invalidLines = 0;

    public static void main(String[] args) {

        ArrayList<Integer> scores = readScores("scores.txt");

        if (scores.isEmpty()) {
            System.out.println("No valid scores found in the file.");
            return;
        }

        double average = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (int score : scores) {

            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }

            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        writeReport(
                scores,
                average,
                highest,
                lowest,
                countA,
                countB,
                countC,
                countD,
                countF,
                "report.txt"
        );
    }

    // Reads scores from the file and returns valid scores
    public static ArrayList<Integer> readScores(String filename) {

        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    invalidLines++;
                    System.out.println("Warning: Blank line skipped.");
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);

                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                    } else {
                        invalidLines++;
                        System.out.println("Warning: Invalid score range skipped: " + line);
                    }

                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.out.println("Warning: Invalid entry skipped: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return scores;
    }

    // Calculates average score
    public static double calculateAverage(ArrayList<Integer> scores) {

        if (scores.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (int score : scores) {
            total += score;
        }

        return total / scores.size();
    }

    // Writes report to file and prints to terminal
    public static void writeReport(
            ArrayList<Integer> scores,
            double avg,
            int high,
            int low,
            int countA,
            int countB,
            int countC,
            int countD,
            int countF,
            String outputFile) {

        StringBuilder report = new StringBuilder();

        report.append("=== Grade Analysis Report ===\n");
        report.append(String.format("Total scores processed: %d%n", scores.size()));
        report.append(String.format("Invalid lines skipped: %d%n%n", invalidLines));

        report.append(String.format("Average score: %.2f%n", avg));
        report.append(String.format("Highest score: %d%n", high));
        report.append(String.format("Lowest score: %d%n%n", low));

        report.append("Grade Distribution:\n");
        report.append(String.format("A (90-100): %d%n", countA));
        report.append(String.format("B (80-89):  %d%n", countB));
        report.append(String.format("C (70-79):  %d%n", countC));
        report.append(String.format("D (60-69):  %d%n", countD));
        report.append(String.format("F (<60):    %d%n", countF));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(report.toString());
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }

        System.out.println();
        System.out.println(report);
    }
}