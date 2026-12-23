import java.util.*;

public class FirstMin{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int num1 = sc.nextInt();
int num2 = sc.nextInt();
int num3 = sc.nextInt();
int min = Math.min(num1, Math.min(num2, num3));
if(min == num1){
System.out.print("is the first number the smallest yes");
}
else{
System.out.print("is the first number the smallest no");
}


}
}