import java.util.Scanner;

public class logical_problem {
    public static void main(String[] args) {
        System.out.println("welcome to bridgelabz!");
        Scanner sc = new Scanner(System.in);

        
        System.out.println("add two numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("sum:" + c);

        System.out.println("fahrenhit");
        int cel = sc.nextInt();
        int faren = (cel * 9 / 5) + 32;
        System.out.println(faren);

        System.out.println("area of circle");
        double pi = 3.14;
        int r = sc.nextInt();
        double area = pi * r * r;
        System.out.println(area);

        System.out.println("volume of cylinder");
        int h = sc.nextInt();
        double vol = pi * r * h;
        System.out.println("volume:" + vol);

       
        // 1. Calculate Simple Interest
        System.out.println("simple interest");
        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        double time = sc.nextDouble();
        double simpleInterest = (principal * rate * time) / 100;
        System.out.println("Simple Interest:" + simpleInterest);

        // 2. Perimeter of a Rectangle
        System.out.println("perimeter of rectangle");
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        double perimeter = 2 * (length + width);
        System.out.println("Perimeter:" + perimeter);

        // 3. Power Calculation
        System.out.println("power calculation");
        double base = sc.nextDouble();
        double exponent = sc.nextDouble();
        double power = Math.pow(base, exponent);
        System.out.println("Result:" + power);

        // 4. Calculate Average of Three Numbers
        System.out.println("average of three numbers");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        double num3 = sc.nextDouble();
        double average = (num1 + num2 + num3) / 3;
        System.out.println("Average:" + average);

        // 5. Convert Kilometers to Miles
        System.out.println("kilometers to miles");
        double kilometers = sc.nextDouble();
        double miles = kilometers * 0.621371;
        System.out.println("Miles:" + miles);

        sc.close();
    }
}
