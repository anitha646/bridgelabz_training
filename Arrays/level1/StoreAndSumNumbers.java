import java.util.Scanner;

public class StoreAndSumNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        System.out.println("Enter up to 10 positive numbers (enter 0 or a negative number to stop):");
        while (true) {
            double entry = input.nextDouble();
            if (entry <= 0 || index == 10) {
                break;
            }
            numbers[index] = entry;
            index++;
        }

        System.out.print("Entered numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i] + " ");
            total += numbers[i];
        }
        System.out.println();
        System.out.println("Sum of all numbers: " + total);

        input.close();
    }
}
