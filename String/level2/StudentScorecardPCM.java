import java.util.Scanner;

public class StudentScorecardPCM {
    public static int[][] generateRandomScores(int numStudents) {
        int[][] scores = new int[numStudents][3];
        for (int i = 0; i < numStudents; i++) {
            scores[i][0] = (int) (Math.random() * 90) + 10; // Physics
            scores[i][1] = (int) (Math.random() * 90) + 10; // Chemistry
            scores[i][2] = (int) (Math.random() * 90) + 10; // Maths
        }
        return scores;
    }

    public static double[][] calculateTotalsAndPercentages(int[][] scores) {
        double[][] metrics = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = Math.round((total / 3.0) * 100.0) / 100.0;
            double pct = Math.round(((total / 300.0) * 100.0) * 100.0) / 100.0;

            metrics[i][0] = total;
            metrics[i][1] = avg;
            metrics[i][2] = pct;
        }
        return metrics;
    }

    public static String[][] calculateGrades(double[][] metrics) {
        String[][] grades = new String[metrics.length][1];
        for (int i = 0; i < metrics.length; i++) {
            double pct = metrics[i][2];
            if (pct >= 80) {
                grades[i][0] = "A";
            } else if (pct >= 70) {
                grades[i][0] = "B";
            } else if (pct >= 60) {
                grades[i][0] = "C";
            } else if (pct >= 50) {
                grades[i][0] = "D";
            } else if (pct >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }
        return grades;
    }

    public static void displayScorecard(int[][] scores, double[][] metrics, String[][] grades) {
        System.out.printf("%-8s %-8s %-10s %-8s %-8s %-10s %-12s %-6s%n",
            "Student", "Physics", "Chemistry", "Maths", "Total", "Average", "Percentage", "Grade");
        System.out.println("----------------------------------------------------------------------------");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%-8d %-8d %-10d %-8d %-8.0f %-10.2f %-11.2f%% %-6s%n",
                (i + 1), scores[i][0], scores[i][1], scores[i][2],
                metrics[i][0], metrics[i][1], metrics[i][2], grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();

        int[][] scores = generateRandomScores(numStudents);
        double[][] metrics = calculateTotalsAndPercentages(scores);
        String[][] grades = calculateGrades(metrics);

        displayScorecard(scores, metrics, grades);
        scanner.close();
    }
}
