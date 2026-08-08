import java.util.*;
public class addevenodd {
 public static void main (String[] args){
    System.out.println("how many numbers you want to enter?");
   Scanner sc=new Scanner(System.in);
   int n = sc.nextInt();
   int evenSum=0;
   int oddSum=0;
   System.out.println("enter the numbers ");
   for (int i = 0; i < n; i++) {
    int num = sc.nextInt();
    if(num%2==0){
        evenSum=num+evenSum;

    }
    else{
        oddSum=num+oddSum;
    }
       
   }
  System.out.println("even sum is "+evenSum);
  System.out.println("odd sum is "+oddSum);
   

 }   
}
