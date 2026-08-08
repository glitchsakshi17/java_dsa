import java.util.Scanner;

public class subarr {

    public static void subarray(int arr[]){

        for(int i=0;i<arr.length;i++){
           int start = i;
           for(int j=i+1;j<arr.length;j++){
            int end=j;
            for (int k=start;k<=end;k++){
               System.out.print(arr[k]+" ");
            }
            System.out.println();
           }
           System.out.println();

        }
    }

    

    public static void main (String[] args){
        System.out.println("enter the lenth of the array");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements in arr");
        for(int i=0;i<n;i++){  
            arr[i]=sc.nextInt();
        }
       subarray(arr);
    }
    
}
