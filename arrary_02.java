



public class arrary_02{
    public static void main(String[]args){
        System.out.println("declaring and traversing a 2-d array !" );

       int  [][] flats   = new int [2][3]; 

       flats [0][0] = 101;
       flats [0][1] = 102;
       flats [0][2] = 201;
       flats [1][0] = 202;
       flats [1][1] = 203;
       flats [1][2] = 204;

       System.out.println("printing a 2-D array !(using for loops)");

       for(int i=0; i<flats.length; i++   ){
        for(int j =0; j<flats[i].length; j++ ){
            System.out.println(flats[i][j]);
            System.out.println(" ");



        }
        System.out.println("");



       }


















    }
}