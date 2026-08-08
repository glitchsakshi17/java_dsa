import java.util.Scanner;

public class binomial {

    public static int factorial(int num1){
        int f=1;
        for (int i = 1; i <= num1; i++){
            f=f*i;
        }
        return f;
    }

    public static void main(String[] args) {
        System.out.println("enter n");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("enter r");
        int r = sc.nextInt();
        int nf=factorial(n);
        int rf=factorial(r);
        int g=n-r;
        int gf=factorial(g);
        int G= nf / (rf *gf);
        System.out.println("the binomial function is "+G);

    }
    
}
