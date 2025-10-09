package practiceset;

import java.util.Scanner;

public class practiceset7_2 {
     static void printPattern(int n){
        for(int i=0; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
                System.out.print(" ");
            }
            System.out.print("\n");
        }

         for(int i=0; i<=n; i++){
             for(int j=i; j<=n; j++){
                 System.out.print("*");
                 System.out.print(" ");
             }
             System.out.print("\n");
         }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        printPattern(num);

    }
}
