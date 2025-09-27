package practiceset;
import java.util.Scanner;

public class Practiceset3 {
    //write a java program to convert string from upper case to lowercase
   public  static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       String name = sc.next();

       String lower_name = name.toLowerCase();
       System.out.println("The lower case of " +name+" is "+ lower_name);
   }
}
