import java.util.*;

public class reverseprint {
    public static void main(String[] args) {
        System.out.println("enter a number that you want to reverse ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int reverse=0;
        while(n>0){
            int LastDigit=n%10;
            reverse=reverse*10+LastDigit;
            n=n/10;
        }
        System.out.println(reverse);


    }
    
}
