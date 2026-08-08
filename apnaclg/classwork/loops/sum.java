import java.util.Scanner;
public class sum {
   
    public static void main(String[] args) {
        System.out.println("enter a number");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum =0;
        int i=1;

        while(i<=n){
            sum=sum+i;
            System.out.println(sum);
            i++;
        }


        
    }
}
