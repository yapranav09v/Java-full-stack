package practiceset;
import java.util.Scanner;

public class practiceset4_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int maths, chemistry, physics;
        System.out.println("Enter a marks of maths: ");
        maths = sc.nextInt();
        System.out.println("Enter a marks of chemistry: ");
        chemistry = sc.nextInt();
        System.out.println("Enter a marks of physics: ");
        physics = sc.nextInt();

        int total = maths + chemistry + physics;
        int percentage = total/3;

        if(percentage>=40 && maths>=33 && chemistry>= 33 && physics>=33){
            System.out.println("You passed with "+ percentage + "%");
        }else{
            System.out.println("You failed with "+ percentage +"%!!!");
        }
    }
}
