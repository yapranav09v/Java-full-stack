public class Array_java {
    public static void main(String[] args){
        int [] my_array = new int[5];
        int [] Total_array = {1, 2, 3, 4, 5};
        my_array[0] = 3;
        my_array[1] = 67;
        my_array[2] = 45;
        System.out.println(my_array[2]);

        int length = Total_array.length;
       for(int i=0; i<length; i++){
           System.out.println(Total_array[i]);
       }

        System.out.println("printing the array in the reverse order!!");
       //reversing and diplaying array in the reverse order
        for(int i=Total_array.length-1; i>=0; i--){
            System.out.println(Total_array[i]);
        }
        //diplaying array elements using for each loop
        System.out.println("For each loop");
        for(int element : Total_array){
            System.out.println(element);
        }
    }
}
