package twoDarray;
import java.util.Scanner;
public class TwoDarrCreat {
    public static void print(int[][] matrix){
        System.out.println("the array is");
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
             System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
      System.out.println("enter the number of rows in the array");
      Scanner sc=new Scanner(System.in);
      int n = sc.nextInt();
      System.out.println("enter the number of col in the array");
      int m=sc.nextInt();
      int matrix[][]=new int[n][m];
      System.out.println("enter the elements in the array");
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
             matrix[i][j]=sc.nextInt();
        }
      }
      print(matrix);

    }
}
