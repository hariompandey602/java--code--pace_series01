
import java .util.*;

public class exception{
    public static void main (String [] args){
        int []x = new int[4];
        x [0] = 34;
        x [1] = 35;
        x [2] = 37;
        x [3] = 24;

        
        System.out.println("enter your array");
        Scanner Sc = new Scanner(System.in);
        int ind = Sc.nextInt();
        
        boolean flag = true;
        while(flag){
            System.err.println(x[ind]);
            flag = false;

        


       try{
        System.err.println("ready to catch exception");
       }
        catch(ArithmeticException e){
        System.out.println("");
        
       }

       try { 
        System.out.println(x[ind]);
        System.err.println("error catch sussesfully");
       
       }
       catch(ArrayIndexOutOfBoundsException e){
        System.out.println("sorry, ! this element does'nt exist");

       }
      
       


       }
       System.err.println("END OF THE CODE");


       
    }

    
    }

    
    
