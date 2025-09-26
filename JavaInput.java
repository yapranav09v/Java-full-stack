import java.util.Scanner;
public class JavaInput {
    public static void main(String[] args){
//        System.out.println("Taking input from the user");
        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter a first number: ");
//        int num1 = sc.nextInt();
//        System.out.println("Enter a second number: ");
//        int num2 = sc.nextInt();
//        int Total = num1 + num2;
//        System.out.println("The number is: "+ Total);
//
//        //using hasnextInt to check whether number is integer or not
//        System.out.println("Enter the number to check : ");
//        boolean b = sc.hasNextInt();

        //taking word as a input
        System.out.println("Enter your name: ");
        String myname = sc.next();
        //using nextLine() to take whole line as a input in java
        System.out.println("What you have to say: ");
        String words = sc.nextLine();

        System.out.println("Your name is "+ myname + " and you said "+words+" ");

    }
}
