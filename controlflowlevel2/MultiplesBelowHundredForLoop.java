import java.util.Scanner;

public class MultiplesBelowHundredForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = sc.nextInt();

        if (number > 0 && number < 100) {
            System.out.print("Multiples of " + number + " below 100: ");
            for (int i = 100; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.print(i + " ");
                    continue;
                }
            }
            System.out.println();
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }
        sc.close();
    }
}
