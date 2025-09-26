import java.util.Scanner;
public class JavaSwitch {
    public static void main(String[] args){
        System.out.println("Enter Your choice: ");
        Scanner sc = new Scanner(System.in);
        int myNum = sc.nextInt();

        switch (myNum) {
            case 1 -> System.out.println("its a one");
            case 2 -> System.out.println("Its a two");
            default -> System.out.println("none");
        }
    }
}
