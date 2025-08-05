


/*

public class pace_series1{
    public static void main(String[] args) {
        int num = 9847;
        int temp,sum=0;

        while(num != 0){
          temp =  num % 10;
           num = num / 10; 
           
          sum = sum +temp;
    }
    System.out.println(sum);
    System.out.println("hdh");
}



}
*/

// Q19)) JAVA PROGRAHM TO REVERSE 3 DIGIT NUMBER

/*

public class pace_series1{
    public static void main(String[] args) {
        int num = 987, reverse = 0 , lastDigit;
        while(num >0){

            lastDigit = num % 10;

            reverse = reverse * 10 + lastDigit;
            num = num /10;
            System.err.println(num);
        }
        System.out.println(reverse);

       
    }
}
*/

// Q20)) JAVA PROGRAHM TO CALCULATE AREA OF A CIRCLE 


/*
import java.util.*;

public class pace_series1{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("ENTER THE RADIUS OF THE CIRCLE");
        
        double area , radius;
        radius = input.nextDouble();
        double pi = 3.14;

        area = pi * radius * radius;

        System.out.println("THE AREA OF THE CIRCLE IS !" +" "+ area);
        System.out.println("HAPPY COADING JOURNEY");

    }
}
*/

// Q21)) JAVA PROGRAH TO DISPLAY FIBONACCHI SERIES (WHER NO. OF TERM MUST BE TAKEN AS INPUT FROM USER)
// each number is the sum of previous two numbers

/*
import java.util.*;

public class pace_series1{
    public static void main(String[] args) {
        System.out.println("ENTER THE NUMBER OF TERMS : !");
        Scanner input = new Scanner(System.in);
        int c = input.nextInt();
        int a = 0, b = 1 ;

        for( int i = 0 ; i< c ; i++){
          int  n = a + b;
            a = b;
            b = n;
        
        System.out.printf("%d" ,   a );
        

        }
    }
}
*/

//Q22)) SWITCH CASE STATMENT IN JAVA --USED FOR WHEN WE HAVE A MULTIPLE CHOICE BETWEEN NO. OF ALTERNATIVES

/*
import java.util.*;
public class pace_series1{

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age;
        System.out.println("ENTER THE AGE !: ");
        age = input.nextInt();

        switch(age){
            case 18:
                System.out.println("you are an adult");
                break;

                case 21:
                System.out.println("you are a working proffesional");
                break;

                case 60:
                System.out.println("you are old");
                break;

                case 90:
                System.out.println("you gonna die soon");
                break;

                default:
                    System.out.println("invalid user input");
                    break;
                




        }
        
    }
}

// Q23)) CALCULATER USING SWITCH CASE IN JAVA (OPRENDS MUST BE TAKEN AS INPUT FROM USER )
*/

/*
import java.util.*;

public class pace_series1 {
    public static void main(String[] args) {
        int a, b, res;
        String opr;
        char choice;

        Scanner input = new Scanner(System.in);

        do {
            System.out.println("ENTER THE FIRST NUMBER:");
            a = input.nextInt();

            System.out.println("ENTER YOUR SECOND NUMBER:");
            b = input.nextInt();

            System.out.println("SELECT THE OPERATION YOU WANT TO PERFORM (+, -, *, /):");
            opr = input.next();

            switch (opr) {
                case "+":
                    res = a + b;
                    System.out.println("RESULT IS: " + res);
                    break;

                case "-":
                    res = a - b;
                    System.out.println("RESULT IS: " + res);
                    break;

                case "*":
                    res = a * b;
                    System.out.println("RESULT IS: " + res);
                    break;

                case "/":
                    try {
                        res = a / b;
                        System.out.println("RESULT IS: " + res);
                    } catch (ArithmeticException e) {
                        System.out.println("ERROR: Cannot divide by zero.");
                    }
                    break;

                default:
                    System.out.println("Invalid operation selected");
            }

            System.out.println("Do you want to perform another operation? (y/n):");
            choice = input.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("HARD WORK ALWAYS PAYS OFF");
        input.close();
    }
}
*/

//

/*
public class pace_series1{
    public static void main(String[] args) {
        String  str1 = "a";
        String str2 ="A";
        int reasult ;
        reasult = str1.compareTo(str2);
        System.out.println(reasult);

        

       
    }

}
*/
/*
public class pace_series1{
    public static void main (String args[]){
        String s1 = new String("hariom");
        String s2 = new String("hariom");
        System.out.println(s1 == s2);// string class constructar invocation
        // two diffrent refrence is created in memory hence (allocated in heap area and SCP)HENCE it's false
        String s3 = "hariom";
        String s4 = "hariom";
           System.out.println(s3 == s4);// true two diffrent refrence point same thing in SCP
           System.out.println(s1.equals(s2));// this method is used for checking content from both string;
        

    }
}
*/

/*
public class pace_series1{
    public static void main(String args []){
        String s1 = " ";
         int a = s1.length();
         if(a == 0){
            System.out.println("it's an empty string ");
         }
         else{
            System.out.println("not an empty sring");
         }
         System.out.println(s1.isEmpty());

    }
}
*/

// STRING CONCATINATION METHOD IN JAVA//

/*
public class pace_series1{
    public static void main(String [] args){
        String s1 = "hariom";
        String s2 = "pandey";
        System.out.println(s1 + s2);// concatinate both string here//
        System.out.println(s1 + " " +s2);
        System.out.println( "hariom" + 10);
        System.out.println( "hariom" + 10 +20 +30);// Java evaluates expressions from left to right, 
        //and when it encounters a String and a number, it treats the + as string concatenation, not arithmetic addition.
        System.out.println(10 +20 +23+"hariom");
        System.out.println(20 +20 +"sumit" +23);
        System.out.println(20 +20 +"tumit" + 30/12);


    }
}
*/

public class pace_series1{
    public static void main(String [] args){
        String s1 = "hariom pandey"; 
        String s2 = "";

         s1.replace("har", "ioi");// repalce methand of string class it replace the specific char from another character
         System.out.println(s1.replace("har", "ioi"));

    }
}




    




