package practiceset;

import java.util.Scanner;

public class Practiceset6_6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [] My_array = {2,  4, 6, 1, 10};
        int min = My_array[0];
        for(int i=0; i<My_array.length; i++){
            if(min>My_array[i]){
                min = My_array[i];
            }
        }
        System.out.println("The minimum number is: "+ min);
    }
}
