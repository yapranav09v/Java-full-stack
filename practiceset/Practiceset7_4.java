import java.util.Scanner;

public class Practiceset7_4 {

    static int sumOfNumbers(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumOfNumbers(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = sumOfNumbers(n);
        System.out.println("Sum of first " + n + " natural numbers is: " + sum);

    }
}
