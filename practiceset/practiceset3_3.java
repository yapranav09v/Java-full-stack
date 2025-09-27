package practiceset;
import java.util.Scanner;

public class practiceset3_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.println("Enter your name: ");
        name = sc.next();
        String line = "Hello, <name> have a good day!";
        String replace = line.replace("<name>", name);
        System.out.println(replace);
    }
}
