import java.util.Scanner;

public class first_even_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 10; i >= 0; i--
        ) {
            System.out.printf("%d x %d = %d\n", n, i, n * i);
        }
    }
}
