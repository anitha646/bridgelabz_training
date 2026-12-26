import java.util.Scanner;

public class PowerOfNumberForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base number and power (positive integers): ");
        int number = sc.nextInt();
        int power = sc.nextInt();

        if (number > 0 && power > 0) {
            int result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println("Result: " + result);
        } else {
            System.out.println("Both inputs must be positive integers.");
        }
        sc.close();
    }
}
