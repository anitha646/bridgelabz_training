import java.util.*;
public class control_flow{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
if(n/5 == 0){
System.out.print("is the number " + n + "divisible by 5 yes" );
}
else{
System.out.print("is the number " + n + "divisible by 5 no" );
}