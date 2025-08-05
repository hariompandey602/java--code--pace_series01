//  Recursion == a function in java can call itself ; such calling of function by itself is called recursive calling
// sum of n  natural no. using recusion 

public class recursion {

    public static void printSum(int n, int sum, int i) {
        if (i > n) {
            System.out.println("Sum of first " + n + " natural numbers is: " + sum);
            return;
        }

        sum += i;
        printSum(n, sum, i + 1); // recursive call
    }

    public static void main(String[] args) {
        int n = 5;
        printSum(n, 0, 1);
    }
}

