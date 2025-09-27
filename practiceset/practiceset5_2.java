package practiceset;

import java.util.Scanner;

public class practiceset5_2 {
    public  static void main(String[] args){
        int n,i=1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        n = sc.nextInt();
        int sum=0;
        while(i <= n){
            if(i%2==0){

                sum = sum + i;
            }
            i++;
            System.out.println("The sum is: "+ sum);
        }

    }
}
