package practiceset;

public class Practiceset6_1 {
    public static void main(String[] args){
        float [] float_array = {23.5f, 34.2f, 66.3f, 93.5f, 54.4f };
        float sum = 0;
        for(int i=0; i<float_array.length; i++){

             sum = sum + float_array[i];
        }
        System.out.println("The sum of array is: "+ sum);
    }
}
