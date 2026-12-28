import java.util.Scanner;

public class SimpleInterestCalculator {

    
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        double time = sc.nextDouble();
      System.out.print("The Simple Interest is " + calculateSimpleInterest(principal, rate, time) 
    + " for Principal " + principal + ", Rate of Interest " + rate + " and Time " + time);


        
        
        sc.close();
    }
}
