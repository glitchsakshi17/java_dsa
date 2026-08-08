

import java.util.Scanner;

public class whileloop2 {
    public static void main(String[] args) {
        System.out.println("Enter a number:");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int c = 1;
        while (c <= n) {
            System.out.println(c);
            c++;
        }

        sc.close();
    }
}

