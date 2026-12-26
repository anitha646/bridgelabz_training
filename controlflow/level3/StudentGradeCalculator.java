import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks for Physics, Chemistry, and Maths: ");
        double physics = sc.nextDouble();
        double chemistry = sc.nextDouble();
        double maths = sc.nextDouble();

        double averageMark = (physics + chemistry + maths) / 3.0;
        String grade;
        String remarks;

        if (averageMark >= 80) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "(Level 1- , too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        System.out.printf("Average Mark: %.2f%%%n", averageMark);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        sc.close();
    }
}
