package practiceset;

import java.util.Scanner;

class square{
    public int side;
    public int Area;
    public int Perimeter;
    Scanner sc = new Scanner(System.in);

    public void input_side(){
        System.out.println("Enter square side: ");
        side = sc.nextInt();
    }
    public void area_of_square(){
        Area = side*side;
        System.out.println("The Area of square is : "+Area);
    }
    public void perimeter_of_square(){
        Perimeter = 4*side;
        System.out.println("The Perimeter of square is : "+ Perimeter);
    }
}

public class practiceset8_2 {
    public static  void main(String[] args){
        square obj = new square();
        obj.input_side();
        obj.area_of_square();
        obj.perimeter_of_square();
    }
}
