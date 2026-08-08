package other;

import java.util.Scanner;

public class lec2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a word\n");
        String input = sc.next();//for single word
        System.out.println(input);

        System.out.println("enter a line");
        String line = sc.nextLine();//for whole line
        System.out.println(line);
      
        //for int nextInt()
        //for nextFloat()

       sc.close();
    }

}
