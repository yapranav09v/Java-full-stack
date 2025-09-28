package practiceset;

import java.util.Scanner;

public class Practiceset6_5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [] My_array = {2, 8, 12, 6};
        int Max = My_array[0];
        for(int i=0; i<My_array.length; i++){
            if(My_array[i]>Max){
                Max = My_array[i];
            }
        }
        System.out.println("The maximum number : "+ Max);
    }
}
