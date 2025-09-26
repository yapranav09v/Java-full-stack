package practiceset;
import java.util.Scanner;

public class practiceset2_2 {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int a, b, c;
       System.out.println("Enter number a: ");
       a = sc.nextInt();
       System.out.println("Enter number b: ");
       b = sc.nextInt();
       System.out.println("Enter number c: ");
       c = sc.nextInt();

       if(a>=b && a>=c){
           System.out.println("The number a is greater "+ a);
       }
       else if(b>=c){
           System.out.println("The number b is greater "+ b);
       }else{
           System.out.println("The number is c greater "+ c);
       }
   }

}
