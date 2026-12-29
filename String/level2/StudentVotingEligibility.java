import java.util.Scanner;

public class StudentVotingEligibility {
    public static int[] generateRandomAges(int n) {
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = (int) (Math.random() * 90) + 10;
        }
        return ages;
    }

    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);
            if (ages[i] < 0) {
                result[i][1] = "false";
            } else if (ages[i] >= 18) {
                result[i][1] = "true";
            } else {
                result[i][1] = "false";
            }
        }
        return result;
    }

    public static void displayEligibilityTable(String[][] table) {
        System.out.printf("%-10s %-10s %-15s%n", "Student", "Age", "Can Vote");
        System.out.println("-----------------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%-10d %-10s %-15s%n", (i + 1), table[i][0], table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 10;
        int[] ages = new int[n];

        System.out.println("Enter ages for 10 students (or enter negative number to auto-fill random 2-digit ages):");
        int firstInput = scanner.nextInt();
        if (firstInput < 0) {
            ages = generateRandomAges(n);
            System.out.println("Generated random 2-digit ages for 10 students.");
        } else {
            ages[0] = firstInput;
            for (int i = 1; i < n; i++) {
                ages[i] = scanner.nextInt();
            }
        }

        String[][] eligibilityTable = checkVotingEligibility(ages);
        displayEligibilityTable(eligibilityTable);
        scanner.close();
    }
}
