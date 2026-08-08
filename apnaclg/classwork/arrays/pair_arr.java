import java.util.Scanner;

public class pair_arr{

    public static void pairs(int arr[]){
       
        for(int i=0;i<arr.length-1;i++){
            int cur=arr[i];
            for(int j=i+1;j<arr.length;j++){
              System.out.print("("+cur+","+arr[j]+")");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        System.out.println("enter the lenghth of an array");
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new  int[n];
        System.out.println("enter the elements in an array");
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();

        }
     pairs(arr);   
    }

}
