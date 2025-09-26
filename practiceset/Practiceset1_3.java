package practiceset;
import java.util.Scanner;

public class Practiceset1_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double KM;
        System.out.println("Enter the kilometers: ");
        KM = sc.nextDouble();
        double mile = KM * 0.621371;

        System.out.println("The " + KM  + "km is "+ mile +"miles ");
    }
}
