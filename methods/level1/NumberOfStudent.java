import java.util.Scanner;

public class  NumberOfStudent{


    public static double NumberOfStudent(double n) {
        return  (n * (n - 1)) / 2 ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n = sc.nextDouble();
       

        
        double st = NumberOfStudent(n);
      System.out.print(st);

       
        sc.close();
    }
}

