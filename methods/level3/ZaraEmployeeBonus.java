public class ZaraEmployeeBonus {

    public static double[][] generateEmployeeData(int count) {
        double[][] data = new double[count][2];
        for (int i = 0; i < count; i++) {
            // 5-digit salary (10000 to 99999)
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            // Years of service (1 to 10 years)
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }

    public static double[][] calculateBonusAndNewSalary(double[][] employeeData) {
        double[][] updatedData = new double[employeeData.length][2];
        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][0];
            double yearsOfService = employeeData[i][1];
            double bonusRate = (yearsOfService > 5) ? 0.05 : 0.02;
            double bonus = oldSalary * bonusRate;
            double newSalary = oldSalary + bonus;

            updatedData[i][0] = newSalary;
            updatedData[i][1] = bonus;
        }
        return updatedData;
    }

    public static void displaySummaryTable(double[][] employeeData, double[][] updatedData) {
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;

        System.out.println("Emp | Old Salary | Years | Bonus Amount | New Salary");
        System.out.println("------------------------------------------------------");
        for (int i = 0; i < employeeData.length; i++) {
            double oldSal = employeeData[i][0];
            int years = (int) employeeData[i][1];
            double newSal = updatedData[i][0];
            double bonus = updatedData[i][1];

            totalOldSalary += oldSal;
            totalNewSalary += newSal;
            totalBonus += bonus;

            System.out.printf("%-3d | %10.2f | %-5d | %12.2f | %10.2f%n",
                    (i + 1), oldSal, years, bonus, newSal);
        }
        System.out.println("------------------------------------------------------");
        System.out.printf("TOTAL: Old = %.2f | Bonus = %.2f | New = %.2f%n",
                totalOldSalary, totalBonus, totalNewSalary);
    }

    public static void main(String[] args) {
        double[][] employeeData = generateEmployeeData(10);
        double[][] updatedData = calculateBonusAndNewSalary(employeeData);
        displaySummaryTable(employeeData, updatedData);
    }
}
