import java.util.Scanner;

public class CollinearPoints {

    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        // Cross-multiplication avoids division-by-zero for vertical lines:
        // (y2 - y1)/(x2 - x1) == (y3 - y2)/(x3 - x2) == (y3 - y1)/(x3 - x1)
        double diff1 = (y2 - y1) * (x3 - x2);
        double diff2 = (y3 - y2) * (x2 - x1);
        double diff3 = (y3 - y1) * (x2 - x1);
        double diff4 = (y2 - y1) * (x3 - x1);
        return Math.abs(diff1 - diff2) < 1e-9 && Math.abs(diff3 - diff4) < 1e-9;
    }

    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return Math.abs(area) < 1e-9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample check: A(2, 4), B(4, 6), C(6, 8)
        System.out.println("Sample check for A(2, 4), B(4, 6), C(6, 8):");
        System.out.println("Collinear by slope formula: " + areCollinearBySlope(2, 4, 4, 6, 6, 8));
        System.out.println("Collinear by area formula: " + areCollinearByArea(2, 4, 4, 6, 6, 8));

        System.out.print("
Enter x1 y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        System.out.print("Enter x2 y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        System.out.print("Enter x3 y3: ");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        System.out.println("Collinear by slope formula: " + areCollinearBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Collinear by area formula: " + areCollinearByArea(x1, y1, x2, y2, x3, y3));

        sc.close();
    }
}
