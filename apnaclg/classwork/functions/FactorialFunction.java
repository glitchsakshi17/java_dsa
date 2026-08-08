
import java.util.Scanner;

public class FactorialFunction {

    // function to calculate factorial
    public static int factorial(int n) {
        int fact = 1;

        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = factorial(num);  // calling the function

        System.out.println("Factorial of " + num + " is: " + result);
    }
}