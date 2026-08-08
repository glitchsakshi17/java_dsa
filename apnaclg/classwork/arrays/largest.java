import java.util.Scanner;

public class largest {

    public static int largest_in_arr(int arr[] ){
        
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
            
        }
        return largest;
    }
    
    public static void main(String[] args) {
        
        System.out.println("enter the length of the array");
            Scanner sc= new Scanner (System.in);
           
            int arrlen= sc.nextInt();
    
            int arr[]=new int[arrlen];
           
           System.out.println("enter the elements of the arr");
            for(int i=0;i<arrlen;i++)
            {
                arr[i]=sc.nextInt();
            }

           

            System.out.println("the largest is"+largest_in_arr(arr));
    }

}
