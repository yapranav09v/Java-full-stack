package practiceset;

import java.util.Scanner;

public class practiceset7_6 {
    static void running(int n){
        if(n==0){
            return;
        }else{
            System.out.println(n);
        }
        running(n-1);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        running(n);
    }
}
