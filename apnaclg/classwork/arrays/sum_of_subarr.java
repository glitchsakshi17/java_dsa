
import java.util.Scanner;

public class sum_of_subarr {
    
    public static void sum_of_subarrys(int arr[]) {
        int currsum;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int start=i;
            for(int j=i+1;j<arr.length;j++){
                int end=j;
                currsum=0;
                for(int k=start;k<=end;k++){
                    currsum += arr[k];
                    
                    System.out.print(currsum+" ");
                     if(maxsum<currsum){
                        maxsum=currsum;
                     }
                }
            }
        }
        System.out.println("max sum" +maxsum);
        

    }

    public static void main(String[] args) {
        System.out.println("enter the length of the array");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("enter the elements in the arrays");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }

        sum_of_subarrys(arr);
    }
}
