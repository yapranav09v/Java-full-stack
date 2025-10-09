package practiceset;

import java.util.Scanner;

class employee{
    public int salary;
    public String name;
    public String change_name;
    Scanner sc = new Scanner(System.in);

    public void get_salary(){
        System.out.println("Enter a salary: ");
        salary = sc.nextInt();
    }
    public void get_name(){
        System.out.println("Enter a name: ");
        name = sc.next();
    }
    public void display_data(){
        System.out.println("The name is: "+name);
        System.out.println("The salary is: "+ salary);
    }
    public void set_name(){
        System.out.println("Enter a name to change: ");
        change_name = sc.next();
        name = change_name;
    }
}

public class practiceset8_1 {
    public static void main(String[] args){
        employee obj = new employee();
        obj.get_salary();
        obj.get_name();
        obj.display_data();
        obj.set_name();
        obj.display_data();
    }
}
