import java.util.Scanner;

public class TeamBMICalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of persons: ");
        int number = input.nextInt();

        // Columns: 0 -> Weight (kg), 1 -> Height (m), 2 -> BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Enter weight (in kg): ");
            double w = input.nextDouble();
            System.out.print("Enter height (in meters): ");
            double h = input.nextDouble();

            if (w <= 0 || h <= 0) {
                System.out.println("Error: Weight and height must be positive values. Please re-enter.");
                i--;
                continue;
            }

            personData[i][0] = w;
            personData[i][1] = h;
            personData[i][2] = w / (h * h);

            double currentBmi = personData[i][2];
            if (currentBmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (currentBmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (currentBmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\n--- BMI Report (2D Array) ---");
        for (int i = 0; i < number; i++) {
            System.out.printf("Person %d -> Height: %.2f m, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    (i + 1), personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        input.close();
    }
}
