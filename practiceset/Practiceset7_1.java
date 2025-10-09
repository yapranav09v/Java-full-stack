package practiceset;

import java.util.Scanner;

public class Practiceset7_1 {

    void multiplication_table(int n){
        int result;
        for(int i=2; i<11; i++){
            result = n*i;
            System.out.println("The table: "+ result);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the number: ");
        n = sc.nextInt();
        Practiceset7_1 obj = new Practiceset7_1();
        obj.multiplication_table(n);
    }
}
