package practiceset;

import java.util.Scanner;

public class Practicest4_4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int year;
        System.out.println("Enter a year: ");
        year = sc.nextInt();

        if(year%4==0 && year%100!=0){
            System.out.println("The "+year+" is a leap Year");
        }else{
            System.out.println("The "+year+" is not a leap Year!");
        }
    }
}
