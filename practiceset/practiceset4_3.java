package practiceset;

import java.util.Scanner;

public class practiceset4_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long income;

        System.out.println("Enter Total your income: ");
        income = sc.nextLong();

        if(income>250000 && income<=500000){
            float Tax_amount = income - 250000;
            float Tax = (Tax_amount/100)*5;
            System.out.println("The tax for your amount "+ Tax_amount +" is "+ Tax);
        }else if(income>500000 && income<=1000000){
            float Tax_amount = income - 500000;
            float Tax = (Tax_amount/100)*20;
            System.out.println("The tax for your amount "+ Tax_amount +" is "+ Tax);
        } else if (income>1000000){
            float Tax_amount = income - 1000000;
            float Tax = (Tax_amount/100)*30;
            System.out.println("The tax for your amount "+ Tax_amount +" is "+ Tax);
        }else{
            System.out.println("The amount is not Tax valid!!!");
        }
    }

}
