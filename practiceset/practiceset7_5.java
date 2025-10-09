package practiceset;

import java.util.Scanner;

public class practiceset7_5 {
    // 0 1 1 2 3 5 8 13 21 34 55
    static int fibonacci(int n){
        if(n==0){
            return 0;
        }else if(n==1){
            return 1;
        }else{
            return fibonacci(n-1) + fibonacci(n-2);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(fibonacci(n));
    }
}
