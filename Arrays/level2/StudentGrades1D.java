import java.util.Scanner;

public class StudentGrades1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = input.nextInt();

        double[] physics = new double[numStudents];
        double[] chemistry = new double[numStudents];
        double[] maths = new double[numStudents];
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Enter Physics marks: ");
            double p = input.nextDouble();
            System.out.print("Enter Chemistry marks: ");
            double c = input.nextDouble();
            System.out.print("Enter Maths marks: ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Error: Marks cannot be negative. Please enter positive values.");
                i--;
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;

            percentages[i] = (p + c + m) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }

        System.out.println("\n--- Student Results ---");
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("Student %d -> Physics: %.1f, Chemistry: %.1f, Maths: %.1f, Percentage: %.2f%%, Grade: %c%n",
                    (i + 1), physics[i], chemistry[i], maths[i], percentages[i], grades[i]);
        }

        input.close();
    }
}
