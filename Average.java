import java.util.Scanner;
public class Average {
    public static void main(String[] args){
        System.out.println("Finding the Average of marks");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.next();
        System.out.println("Enter the maths marks: ");
        double maths = sc.nextDouble();
        System.out.println("Enter the English marks: ");
        double English = sc.nextDouble();
        System.out.println("Enter the  Geography: ");
        double Geography = sc.nextDouble();
        System.out.println("Enter the  Science: ");
        double Science = sc.nextDouble();
        System.out.println("Enter the History marks: ");
        double History = sc.nextDouble();

        double Total = maths + English + Geography + Science + History;
        double avg = Total/5;

        System.out.println(name + " got "+ avg + " percent");

    }

}
