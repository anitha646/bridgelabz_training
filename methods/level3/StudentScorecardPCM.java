import java.util.Scanner;

public class StudentScorecardPCM {

    public static int[][] generatePCMScores(int numStudents) {
        int[][] scores = new int[numStudents][3];
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < 3; j++) {
                // Random 2-digit marks (10 to 99)
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }
        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100.0;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }
        return results;
    }

    public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println("
Student	Physics	Chem	Maths	Total	Average	Percentage");
        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "	" +
                    scores[i][0] + "	" +
                    scores[i][1] + "	" +
                    scores[i][2] + "	" +
                    results[i][0] + "	" +
                    results[i][1] + "	" +
                    results[i][2] + "%");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents = sc.nextInt();

        int[][] scores = generatePCMScores(numStudents);
        double[][] results = calculateResults(scores);
        displayScorecard(scores, results);

        sc.close();
    }
}
