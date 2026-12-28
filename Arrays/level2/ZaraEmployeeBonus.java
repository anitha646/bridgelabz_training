import java.util.Scanner;

public class ZaraEmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numEmployees = 10;

        double[] salary = new double[numEmployees];
        double[] yearsOfService = new double[numEmployees];
        double[] bonus = new double[numEmployees];
        double[] newSalary = new double[numEmployees];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < numEmployees; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            System.out.print("Salary: ");
            double sal = input.nextDouble();
            System.out.print("Years of Service: ");
            double yos = input.nextDouble();

            if (sal <= 0 || yos < 0) {
                System.out.println("Invalid input! Salary must be > 0 and years of service >= 0. Please re-enter.");
                i--;
                continue;
            }

            salary[i] = sal;
            yearsOfService[i] = yos;
        }

        for (int i = 0; i < numEmployees; i++) {
            double rate = (yearsOfService[i] > 5) ? 0.05 : 0.02;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("\n--- Zara Bonus Payout Summary ---");
        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus Payout: %.2f%n", totalBonus);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);

        input.close();
    }
}
