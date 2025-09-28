package practiceset;

import java.util.Scanner;

public class PracticeSet6_7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int [] My_array = { 1, 3, 2, 4};
        for(int i=0; i<My_array.length-1; i++){
            if(My_array[i] > My_array[i+1]){
                int temp = My_array[i];
                My_array[i] = My_array[i+1];
                My_array[i+1] = temp;

            }

        }
        for(int i=0; i<My_array.length; i++){
            System.out.print(My_array[i]);
            System.out.print(" ");
        }
    }
}
