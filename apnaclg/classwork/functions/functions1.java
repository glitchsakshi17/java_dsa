import java.util.Scanner;

public class functions1 {

    public static int sum(int num1,int num2){//parameters are passed inside the function that we make
        int sum = num1+num2;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("give 2 number that u want to add");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = sum(a,b);//these are arguments as it is passed when the function is called
        System.out.println("sum is "+sum);


    }
}
