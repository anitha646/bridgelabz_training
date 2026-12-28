import java.util.Scanner;

public class TeamBMICalculator {

    public static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weightKg = data[i][0];
            double heightMeters = data[i][1] / 100.0;
            data[i][2] = weightKg / (heightMeters * heightMeters);
        }
    }

    public static String[] determineBMIStatus(double[][] data) {
        String[] statuses = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] teamData = new double[10][3];

        for (int i = 0; i < teamData.length; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            teamData[i][0] = sc.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            teamData[i][1] = sc.nextDouble();
        }

        calculateBMI(teamData);
        String[] statuses = determineBMIStatus(teamData);

        System.out.println("\nPerson | Weight (kg) | Height (cm) | BMI   | Status");
        for (int i = 0; i < teamData.length; i++) {
            System.out.printf("%-6d | %-11.2f | %-11.2f | %-5.2f | %s%n",
                    (i + 1), teamData[i][0], teamData[i][1], teamData[i][2], statuses[i]);
        }

        sc.close();
    }
}
