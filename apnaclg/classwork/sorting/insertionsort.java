import java.util.Scanner;

public class insertionsort {
   
    public static void insert(int arr[]){
       for(int i=1;i<arr.length-1;i++){
         int curr=arr[i];
         int prev=i-1;
         while(prev>=0 && curr<arr[prev]){
            arr[prev+1]=arr[prev];
            prev--;
         }
         arr[prev+1]=curr;
       }
    }
    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
    public static void main(String[] args){
        System.out.println("enter the length of the array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements in the array");
        for(int i=0;i<n;i++){
         arr[i]=sc.nextInt();
        }
        System.out.println("the array before sorting is");
        print(arr);
        insert(arr);
        System.out.println();
        System.out.println("array after sorting is");
        print(arr);


    }
}
