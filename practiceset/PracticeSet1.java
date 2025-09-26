package practiceset;
import java.util.Scanner;

public class PracticeSet1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int maths, physics, chemistry, biology, english;

        System.out.println("Enter the marks of maths: ");
        maths = sc.nextInt();
        System.out.println("Enter the marks of physics: ");
        physics = sc.nextInt();
        System.out.println("Enter the marks of chemistry: ");
        chemistry = sc.nextInt();
        System.out.println("Enter the marks of biology: ");
        biology = sc.nextInt();
        System.out.println("Enter the marks of english: ");
        english = sc.nextInt();

        int total = maths + physics + chemistry + biology + english;
        int percentage = total/5;
        System.out.println("The percentage is: "+percentage+ "%");
        int gpa = percentage/10;
        System.out.println("The GPA is: "+ gpa);


    }
}
