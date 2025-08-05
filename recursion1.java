



  /* public class recursion1{
    public static void printNumber(int a){
        if(a == 6){
            return;
        }
        System.out.println(a);
        printNumber( a + 1);


    }
    public static void main(String[] args) {
        int a =1;
        printNumber(a);
    }



}
*/

public class recursion1{
    public static void printSum(int a ,int sum, int i){
        if(i == a){
             sum += i;
            
            System.out.println(sum);
            return;

        }
        
    }
    public static void main(String[] args) {
        printSum(5 , 0 ,1);
    }

}