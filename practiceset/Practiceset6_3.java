package practiceset;

import java.util.Scanner;

public class Practiceset6_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int size,total=0, average;
        System.out.println("Enter a size of array: ");
        size = sc.nextInt();

        int [] Physics = new int[size];
        for(int i=0; i<size; i++){
            Physics[i] = sc.nextInt();
        }
        System.out.println("The Marks of Student in Physics is: ");
        for(int i=0; i<size; i++){
            System.out.print(" ["+Physics[i]+"] ");
        }

        for(int i=0; i<Physics.length;i++){
            total = total + Physics[i];
        }
        average = total/size;
        System.out.println("\nThe Average of all marks is: "+ average);

    }
}
