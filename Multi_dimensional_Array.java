public class Multi_dimensional_Array {
    public static void main(String[] args){
        //2-D array in java
        int [][] My_array = new int[3][3];
        My_array[0][0] = 101;
        My_array[0][1] = 102;
        My_array[0][2] = 103;
        My_array[1][0] = 201;
        My_array[1][1] = 201;
        My_array[1][2] = 201;
        My_array[2][0] = 103;
        My_array[2][1] = 201;
        My_array[2][2] = 201;


        for(int i=0; i<My_array.length; i++){
            for(int j=0; j<My_array[i].length; j++){
                System.out.print(My_array[i][j]);
                System.out.print(" ");
            }
            System.out.print("\n");
        }


    }
}
