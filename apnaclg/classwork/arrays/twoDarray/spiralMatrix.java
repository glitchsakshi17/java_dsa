package twoDarray;
import java.util.Scanner;
public class spiralMatrix {
   
    public static void printSpiral(int[][] arr){
        int startrow=0;
        int endrow=arr.length-1;
        int startcol=0;
        int endcol=arr[0].length-1;
        while(startrow<=endrow && startcol<=endcol){
            for(int j=startcol;j<=endcol;j++){
                System.out.print(arr[startrow][j]+" ");
            }
            for(int i=startrow+1;i<=endrow;i++){
                System.out.print(arr[i][endcol]+" ");
            }
            for(int j=endcol-1;j>=startcol;j--){
                System.out.print(arr[endrow][j]+" ");
            }
            for(int i=endrow-1;i>=startrow+1;i--){
                System.out.print(arr[i][startcol]+" ");
            }

            startrow++;
            endrow--;
            startcol++;
            endcol--;
        }
        System.out.println();

    }

    public static void main(String args[]){
    System.out.println("enter the number of rows");
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    System.out.println("enter the number of col ");
    int m=sc.nextInt();
    int arr[][]=new int[n][m];
    System.out.println("eneter the elements in the array");
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    
    printSpiral(arr);

    }
}
