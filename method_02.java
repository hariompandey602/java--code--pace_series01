
// we are going to make a java prograhm by creating a method //

import java .util.*;

public class method_02{

    public static int calculatesum(int a, int b){
        int sum =a+b;
        return sum;

    }
    

public static void main(String[]args){

    System .out.println("ADDITION OF TWO NUMBER BY CREATING METHOD OF JAVA");
    System .out.println("ENETER THE VALUE OF A");

    Scanner sc= new Scanner(System.in);
    int a = sc.nextInt();
    System .out.println("ENETER THE VALUE OF B");
    int b = sc.nextInt();
    
    // MAIN FUNCTION CALL//

    int sum = calculatesum( a, b);

    System.out.println("THE SUM OF A AND B IS  :" + sum );





}
}