import java.util.*;
public class primeno {
    public static void main(String[] args){
        System.out.println("enter a number that you want to check prime or not");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        boolean Isprime= true;
        if (n==2){
            System.out.println("it is prime");
        }
        else{
            for(i=2;i<=n-1;i++){
                if(n%i==0){
                    Isprime=false;
                }
                
                
        }
        if(Isprime==true){
            System.out.println("number is prime");
        }
        else{
            System.out.println("number is not prime");
        }


            
        }
    }

}
    

