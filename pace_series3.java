
/*
import java.util.*;
public class pace_series3{
    public static void main(String [] args){
        // checking for a palindrome string 

        Scanner input = new Scanner(System.in);
        System.out.println("ENTER YOUR STRING WHICH YOU WAN TO CHECK");
        String s1 = input.next();
        String rev = "";
    

        for(int i = s1.length()-1; i>=0; i--){
            rev = rev + s1.charAt(i);
        }
        System.out.println(rev);
        if(s1.equals(rev)){
            System.out.println("palindrome string" + " "+ rev);
        }
        else{
            System.out.println("not a palindrome string" + " " +rev);

        }

    }

}
*/
// Q30)) java prograhm to print each word in a string 

/*
public class pace_series3 {
    public static void main(String[] args) {
        String s1 = "JAVA WITH HARIOM";
        String s2 = "";

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);

            if (c != ' ') {
                s2 += c;
            } else {
                System.out.println("WORD OF EACH ELEMENT IN THE STRING: " + s2);
                s2 = "";
            }

            // 👇 This block prints empty words and should be removed
            // if (s2.isEmpty())
            //     System.out.println("WORD OF EACH ELEMENT IN THE STRING: " + s2);
        }

        // ✅ Print the last word after the loop ends
        if (!s2.isEmpty()) {
            System.out.println("WORD OF EACH ELEMENT IN THE STRING: " + s2);
        }
    }
}
*/

/*
public class pace_series3{
    public static void main(String[] args) {
       String s1 = "HaRiom";
       String s2= "";
       
       for(int i = 0; i <s1.length(); i++){
       char c = s1.charAt(i);
        if(Character.isUpperCase(c)){
        System.out.println(c);

       }
       else{
        
    
       }

       }
       
        
    }
}
*/
// Q31)) java prograhm to to print and count uppercase character in a string


/*
import java.util.*;
public class pace_series3{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR STRING ");
        String s1 = sc.nextLine();

        String s2 = "";
        int count = 0 ;
         char c;
        for(int i =0; i <s1.length(); i++){
             c = s1.charAt(i);
            

            
            if(Character.isUpperCase(c)){
                System.out.println( "UPPER CASE CHARACTER" +c);
                s2+= c;
                count ++;

            }
            
            

            }
            System.out.println("the number of uppercase character is" + count);
           
            
        

    }

}
*/
// Q32)) java prograhm to print specific character from the string


/*
import java.util.*;
public class pace_series3{
    public static void main(String [] args){

        String s ;
        String w ="";

        System.out.println("ENTER YOUR STRING");
        Scanner input = new Scanner(System.in);
        s = input.nextLine(); 
        for(int i =0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c!= ' '){
                w+= c;
            }
            else{
                System.out.println("CHARACETER ON THE STRING ! " +w);
                w = "";
            }
             
        }


    }
}
*/

 // Q33)) JAVA PROGRAHM TO COUNT NO. OF WORD IN THE STRING  

/*
public class pace_series3{
    public static void main(String [] args){
        String s ="hariom";
        int count=0;
        for(int i = 0; i<s.length();i++ ){
            char c = s.charAt(i);
            count ++;
        }
        System.out.println("THE NO. OF WORD IN THE STRING IS ! "  + count );

        

        }
        

        }
        */

       

       
      public class pace_series3 {
    static volatile boolean[] flag = {false, false};
    static volatile int turn = 0;
    static int counter = 0;

    static class Process extends Thread {
        int id;
        Process(int id) { this.id = id; }

        public void run() {
            int other = 1 - id;
            for (int i = 0; i < 5; i++) {
                flag[id] = true;
                while (flag[other]) {
                    if (turn != id) {
                        flag[id] = false;
                        while (turn != id); // Busy wait
                        flag[id] = true;
                    }
                }

                // Critical section
                counter++;
                System.out.println("Thread " + id + " Counter: " + counter);

                // Exit section
                turn = other;
                flag[id] = false;
            }
        }
    }

    public static void main(String[] args) {
        new Process(0).start();
        new Process(1).start();
    }
}




