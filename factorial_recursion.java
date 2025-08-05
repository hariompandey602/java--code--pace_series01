// here we find factorial of an no. using itretiva and recursive approch
// logic '' factorial of a no n*factorial(n:(n-1));

 /*   public class factorial_recursion{

public static int factorial(int n){
    if(n==0 || n==1){
        return 1;
    }
    else{
         return n * factorial(n - 1);
    }
    


}
public static void main(String[] args) {
    int n= 5;
    factorial(n);
    System.out.println(" the factorial of the given no. is"   +  "" +factorial(n));
}
}*/

// by itretive approchp


public class factorial_recursion{
    public static int recursion_itretion(int n){
    if(n==0 || n==1){
        return 1;
    }
    else{
        int product = 1;
        for(int i=1;  i<=n;  i++)
        product *= i;
        return product;
    }
    
}
public static void main(String[] args) {
    int n= 0;
    System.out.println("the factorial of the given no is" +"" +recursion_itretion(n) );
}




}