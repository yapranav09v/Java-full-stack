package practiceset;

import java.util.Scanner;

public class practice_set6_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int size;
        System.out.println("Enter the size of array: ");
        size = sc.nextInt();

        int [] My_array = new int[size];

        for(int i=0; i<My_array.length; i++){
                My_array[i] = sc.nextInt();
        }

        for(int i=0; i<My_array.length; i++){
            System.out.print(My_array[i] + " ");
        }

        System.out.println("Enter a element to search: ");
        int element = sc.nextInt();

        boolean flag = false;
        for(int i=0; i<My_array.length; i++){
            if(element==My_array[i]){
                flag = true;
                break;
            }
        }
        if(flag == true){
            System.out.println("The element "+ element+" is present in the array");
        }else{
            System.out.println("The element "+ element+ " is not present in the array!!!");
        }




    }
}
