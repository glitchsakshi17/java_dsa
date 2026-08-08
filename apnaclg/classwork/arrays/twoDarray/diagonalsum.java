package twoDarray;
import java.util.Scanner;
public class diagonalsum {
    public static void diagonal(int[][] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i][i];
        if(i!=arr.length-1-i){
            sum+=arr[i][arr.length-1-i];
        }
        
        }
        System.out.println(sum+" ");
    }
     
    public static void main (String args[]){
        System.out.println("plz enter a square matrix");
       System.out.println("enter the rows of the matrix");
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      System.out.println("enter the col of the matrix");
      int m=sc.nextInt();
      int arr[][]=new int[n][m];
      System.out.println("enter the elements in the matrix");
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
        }
      }

      diagonal(arr);



    }
}
