import java.util.Scanner;

public class Methods_java {

    static int cube(int num){
        return num*num*num;
    }

    void name(){
        System.out.println("hello, what is your name");
    }
    public int sum(int a, int b){
        return a + b;
    }

    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int b = cube(5);
        System.out.println(b);
        Methods_java obj = new Methods_java();
        obj.name();
        int num1;
        int num2;
        System.out.println("Enter the first number: ");
        num1 = sc.nextInt();
        System.out.println("Enter the second number: ");
        num2 = sc.nextInt();
        int result = obj.sum(num1, num2);
        System.out.println("The sum is : "+result);
    }

}
