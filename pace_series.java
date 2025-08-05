// java prograhm to print 100 natural no :

/*
public class pace_series{
    public static void main(String []args){
        int a = 100;
        for(int i =1 ; i<= a ; i++    ){
            System.out.println(i);
        }
    }


}
*/

// Q2) JAVA PROGRAHM TO PRINT 100 WHOLE NUMBER


/*
public class pace_series{
    public static void main(String []arga){
        int j = 0;
        for(int i = 100; i>=j;  j++){
            System.out.println(j);
        }
        System.out.println("END OF THE LOOP");
    }
}

*/

// Q3// JAVA PROGRAHM TO PRINT FIRST 20 EVEN NO,

/*

public class pace_series{
    public static void main(String [] args){
        int j = 0;
        for(int i = 10; i>=j; j++){
            System.out.println(2 * j);
        }
    }
}
*/

// Q4)) JAVA PROGRAHM TO PRINT FIRST 10 ODD NUMBER ;

/*
public class pace_series{
    public static void main(String [] args){
        int a = 0;
        for(int i = 10; i>=a; a++){
            System.out.println(a * 2 +1);
        }
        System.out.println("end of the java prograhm");

    }

}
*/

// Q5)) JAVA PROGRAM TO PRINT SUM OF TWO NUMBER WHERE THESE NUMBER IS TAKEN AS INPUT FROM USER;

/*
import java.util.*;

public class pace_series{
    public static void main(String [] args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("ENTER YOUR FIRST NUMBER");

        int a = Sc.nextInt();
        System.out.println("ENETR YOUR SECOND NUMBER ");
        int b = Sc.nextInt();
       int sum = a + b;
       System.out.println(sum);
       System.out.println("END OF THE JAVA PROGRAHM");

    }
}
*/

// Q6 JAVA PROGRAHM TO CHECK WHETHER A NUMBER IS EVEN OR ODD 

/*
public class pace_series{
    public static void main(String[] args) {
        
    
    int a = 15;

    if (a % 2 == 0) {
        System.out.println( a +"it is a even num");
    }
    else{
        System.err.println( a + " "  + "IT IS AN ODD NUMBER");
    }
}

}
*/

// Q7))

/*

 import java.util.*;

 public class pace_series{
    public static void main(String[] args){

       
        System.out.println("ENTER THE NUMBER TO CHECK");
         Scanner Sc = new Scanner(System.in);


        int num;
        num = Sc.nextInt();

        if(num % 2 == 0){
            System.out.println(num +" " + "IT IS AN EVEN NUMBER" ) ;
        }
        else{
            System.err.println(num + " "+"IT IS AN ODD NUMBER ");
        }

    }
 }
 */

//  Q8)) JAVA PROGRAHM TO PRINT TABLE OF A GIVEN NUMBER 


/*

public class pace_series {
    public static void main(String[] args) {
        int num = 5;

        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            System.out.printf("%d * %d = %d\n", num, multiplier, num * multiplier);
        }
    }
}
*/


/*

import java.util.*;

public class pace_series{
    public static void main(String[] args){
        System.out.println("ENTER THE NUMBER WHICH TABLE U WANT TO GENERATE ");
        Scanner Sc = new Scanner(System.in);

        int num ,multiplier;

        num = Sc.nextInt();
         for ( multiplier = 1; multiplier <= 10; multiplier++) {
            System.out.printf("%d * %d = %d\n", num, multiplier, num * multiplier);
        }

        System.err.println("END OF THE JAVA PROGRAHM");


    }

     
}
*/

// Q9)) JAVA PROGRHM TO CHECK GREATER AMOUNG TWO NUMBER

/*

import java.util.*;
public class pace_series{
    public static void main(String []args){
        int a ;
        int b ;
        System.out.println("ENTER YOUR FIRST NUMBER ");
        Scanner num = new Scanner(System.in);
        a = num.nextInt();

        System.out.println("ENTER YOUR SECOND NUMBER");
        b = num.nextInt();

        if(a>b){
            System.out.println("THIS IS YOUR GEATER NUMBER" + " " + a);
        }
        else{
            System.err.println("THIS IS YOUR GRATER NUMBER" +" " + b);
        }
        System.out.println("THIS IS THE END OF PROGRAHM");
    }
}
*/

// Q10)) gretar among three number where number is taken from as input from user

/*

import java .util.*;

public class pace_series{
    public static void main(String[] args) {
        int a;
        int b;
        int c;
         System.out.println("ENTER YOUR FIRST NUMBER ");
        Scanner num = new Scanner(System.in);
        a = num.nextInt();

        System.out.println("ENTER YOUR SECOND NUMBER");
        b = num.nextInt();
        System.out.println("ENTER YOUR THIRD NUMBER");

      c = num.nextInt();

      if(a>b && a>c){
        System.out.println("FIRST NUMBER IS YOUR GREATAR NUMBER"  + " " + a);
      }
      else if(b>a && b>c){
        System.out.println("SECOND NUMBER IS YOUR GREATAR NUMBER" + " "  + b);
      }

        else{
            System.out.println("THIRD NUMBER IS YOUR GREATAR NUMBER" +" " + c);
        }
        System.out.println("HAPPY CODING");
    }
}
*/

// Q11)) JAVA PROGEAHM TO SWAP TO NUMBER USING THIRD VARIABLE


/*
public class pace_series{
    public static void main(String [] args){
        int  x = 5;
        int y = 10;
        int temp ;
        temp = x;
        x = y;
        y = temp;

         System.out.println("THE VALUE OF x IS" +" " + x);
        System.out.println("THE VALUE OF Y IS" + " " + y);
    }
}

*/

// Q12)) JAVA PROGRAHM TO SWAP TO NUMBER WITHOUT USING THIRD VERIABLE 


/*
public class pace_series{
    public static void main (String [] args){
        int x = 10;
        int y = 15;
        x = x + y;
        y = x - y;
        x = x -y;
        System.out.println(" THE VALUE OF X IS" +" " + x);
        System.out.println(" THE VALUE OF Y IS" +" " + y);
    }
}

// Q14)) JAVA PROGRAH TO FIND FACTORIAL OF NUMBER GIVEN BY USER, usit itretive approch   //


*/

/*
import java .util.*;
public class pace_series{
    public static void main(String [] args){

        int num , product = 1 ;
         System.out.println("ENTER NUMBER ,! FOR WHICH YOU WANT TO CALUCLATE FACTORIAL ");
        Scanner input = new Scanner(System.in);
        num = input.nextInt();

        if(num <= 1){

        
        System.out.println("FACTORIAL OF THE GIVEN NUMBER IS !: 1");
        

        }
        else{
            for(int i = num; i>=1; i--){
                product *= i;

            }
            System.out.println("THE FACTORIAL OF THE GIVEN NUMBER IS" + " " + product);
        }

    }
}
*/
 // Q16)) JAVA PROGRAM TO FIND FACTORIAL OF A GIVEN NUMBER BY RECURSION //

 

    
    /*
    public class pace_series {

    public static int recursion(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * recursion(n - 1);
        }
    }

    public static void main(String[] args) {
        int result = recursion(4);  // Example input
        System.out.println("Result: " + result);
    }
}
*/

/*

import java.util.*;


public class pace_series{
    public static void main(String[] args) {
        int n;
        Scanner input = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER YOU WANT TO CHECK");
        n = input.nextInt();
         int temp = n;
          int r, sum = 0;
          while(n >0){
          
          r = n % 10;
          n = n / 10;
          sum = sum + r * r * r;
          

          }
          if (temp == sum) {
            System.out.println(temp +  " " + "IT'S ASRMSTRONG NUMBER");
              
          }
          else{
            System.out.println( temp + " " + "it's not an armstrong number");
          }

        
        

    }
}
*/


/*
public class pace_series{
    public static void main(String[] args) {
        int a = 10;
        int count = 0;
         for(int i =1; i<= a ; i++){
            if(a % i == 0){
                count++;
            }
            
         }
         if(count == 2){
            System.out.println("prime");
         }
         else{
            System.out.println(" not prime");
         }
    }
}


*/

public class pace_series{
    public static void main(String[] args) {
        int num = 234;
        int temp,sum=0;

        while(num != 0){
          temp =  num % 10;
           num = num / 10; 
           
          sum = sum +temp;
    }
    System.out.println(sum);
    System.out.println("hdh");
}

    private static void Switch(int age) {
        throw new UnsupportedOperationException("Not supported yet.");
    }



}




















