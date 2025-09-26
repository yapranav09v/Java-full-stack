import java.sql.SQLOutput;
import java.util.Scanner;

public class PractiseSet2 {
    public static void main(String[] args){
        System.out.println("Practice Set 2");
        float nr = 7/4f *9/2f ;
        System.out.println(nr);

        //checking the number if it is greater than 8 or not
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        System.out.println(num>8);

        //writing a expression in the java program
        double v = 5;
        double u = 10;
        double a = 12;
        double s = 7.89;
        double formula = (v*v - u*u)/(2*a*s);
        System.out.println(formula);
    }
}
