import java.util.Scanner;

public class functionsin_arr {

    public static void arr_fun(int marks[]){
       for(int i=0;i<marks.length;i++){
         marks[i]=marks[i]+1;
       }
    }
    
    public static void main (String[] args){
        int marks[]=new int[10];
         
        System.out.println("enter the marks ");
        Scanner sc = new Scanner(System.in);
        
        for(int i=0;i<marks.length;i++){
            marks[i]= sc.nextInt();
        }

        arr_fun(marks);


        System.out.println("marks after update is ");
        for (int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }

    }


}
