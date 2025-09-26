import java.util.Scanner;
public class ForLoop {
    public static void main(String[] args){
        System.out.println("For loop");
        //writting a program to print odd number for even its 2i , n is natural numbers and for odd its 2i + 1
        for(int i=0; i<=5; i++){
            int odd = 2*i + 1;
            System.out.println(odd);
        }
        //using a continue
        int i;
        for(i=0; i<5; i++){

            if(i == 2){
                System.out.println("End the loop"+i);
                continue;
            }

        }
        System.out.println("The num" +i);
        System.out.println("After the loop");
        int n=8;
        for( i=n; i>0; i--){
            for(int j=0; j<i; j++){
                System.out.print("*");
            }
            System.out.print("\n");

        }
    }
}
