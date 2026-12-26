import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time period: ");
        double time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest: " + simpleInterest);
        input.close();
    }
}
