

public class meethod_Calling{

    public static int calculSum(int a , int b){
       int sum = a +b;
        return sum ;
        
    }
    public static void main(String[] args) {
          int a = 2;
          int b = 4;
          int sum = calculSum(a,b);
               System.out.println(  "the sum of a and b is"  + " "  + sum);

    }

}