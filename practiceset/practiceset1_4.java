package practiceset;
import java.util.Scanner;

public class practiceset1_4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter the number: ");
        if(sc.hasNextInt()){
            num = sc.nextInt();
            System.out.println("The number is integer " + num);
        }else{
            System.out.println("The number is not integer");
        }
    }
}
