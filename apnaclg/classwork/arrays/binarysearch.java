import java.security.Key;
import java.util.Scanner;

public class binarysearch{
    public static int binary(int arr[],int key){
        int start=0,end=arr.length-1;
        
        while(start<=end-1){
            int mid=(start+end)/2;

            if (arr[mid]==key){
                return mid;
            }
            if(arr[mid]<key){
                start=mid+1;

            }
            else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static void main (String[] args){
        System.out.println("enter the length of the array");
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
      

        System.out.println("enter the elements of the array");
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter the key element ");
        int key = sc.nextInt();

        int result = binary(arr, key);

        if (result==-1){
            System.out.println("key not found");

        }
        else{
            System.out.println("key is found");
        }

    }
}