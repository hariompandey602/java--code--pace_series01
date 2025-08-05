
public class array_addition{
public static void main(String[]args){

   
     // checking whether a element is present in array or not//
    System.out.println("CHECKING WHETHER A ELEMENT IS PRESENT IN ARRAY OR NOT");
    float[] marks ={ 34.5f, 76.5f, 87.5f,98.8f,91.4f, 87.7f, 100.3f  };
    float num = 81.0f;
    boolean isInarray = false;

 
    for(float element : marks){
        if (num == element){

            isInarray = true;
            break;
        }
             

        
            if(isInarray){
                System.out.println("the value is present in the aray");

            }
            else{


                System.out.println("the value is not present in the array");
            }




        }
        



    }
    
   











}




