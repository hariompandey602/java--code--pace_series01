
// I'M gonna to making rock ,papper, sessior ,game using java 


import java.util.*;

public class game{
    public static void main(String[]args){
        System.out.println("rock paapper sessior game in java");

        Scanner sc = new Scanner (System.in);
        System.out.println("enter your choice");

        int userChoise = sc.nextInt();

        // making object of random class
        // 0 for rock ,, 1 for paper , 2 for sessior
        Random random = new Random();
        System.out.println("computer choice");

        int computerInput = random.nextInt (3);

        if(userChoise == computerInput ){
            System.out.println("draw");

        }
        
        else if (userChoise ==0 && computerInput == 2 || userChoise == 1 && computerInput ==0 || userChoise ==2 && 
        computerInput ==1){
            System.out.println("congetuletion !  YOU WON");
        }
        else{
            System.out.println("sorry ! U loss mate");
        }
        System.out.println("computer input is" +" "  + computerInput);


        


    

    }


}