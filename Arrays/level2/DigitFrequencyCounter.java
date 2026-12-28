import java.util.Scanner;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = Math.abs(input.nextLong());

        if (number == 0) {
            System.out.println("Digit 0 occurs 1 time(s).");
            input.close();
            return;
        }

        int[] frequency = new int[10];
        long temp = number;
        while (temp > 0) {
            int digit = (int) (temp % 10);
            frequency[digit]++;
            temp /= 10;
        }

        System.out.println("Digit frequencies in " + number + ":");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i]);
            }
        }

        input.close();
    }
}
