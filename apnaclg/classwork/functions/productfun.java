import java.util.Scanner;

public class productfun {
    
    public static int product(int num1,int num2){
        int product=num1*num2;
        return product;

    }

    public static void main(String[] args) {
        
        System.out.println("enter 2 numbers that u want to multiplay");
        Scanner sc= new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int mul =product(a, b);
        System.out.println("the product of 2 num is "+mul);
    }

    
}
