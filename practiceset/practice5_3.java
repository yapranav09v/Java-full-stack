package practiceset;

import java.util.Scanner;

public class practice5_3 {
    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        n = sc.nextInt();


        for(int i=1; i<=10; i++){
           int sum = n*i;
            System.out.println(sum);
        }
    }
}
