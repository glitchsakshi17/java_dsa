import java.util.Scanner;

public class bubblesort {
    public static void bubblesort(int arr[]){/*bubblesort is something where all the heavy elements are taken to the last 
        by comparing them with the adj elements and swapping */
        for(int turns=0;turns<arr.length-1;turns++){
            for(int j=0;j<arr.length-1-turns;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
            
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
        }
    }
    public static void main(String []args){
        System.out.println("enter the length of the array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the number of elements in the array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        bubblesort(arr);
        System.out.println();
        printarr(arr);

    }

}
