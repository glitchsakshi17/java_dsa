import java.util.Scanner;

public class linear {

    public static int linear_search(int marks[], int key){
     
        for (int i =0;i<marks.length;i++){
            if(marks[i]==key){
                return i;
            }
        }

        return -1;  

    }


    public static void main(String[] args) {



       
        System.out.println("enter the length of the array");
        Scanner sc= new Scanner (System.in);
       
        int arrlen= sc.nextInt();

        int marks[]=new int[arrlen];
       
       System.out.println("enter the elements of the arr");
        for(int i=0;i<arrlen;i++)
        {
            marks[i]=sc.nextInt();
        }

        System.out.println("enter the key element ");
        int key = sc.nextInt();
        
        int result = linear_search(marks, key);

        if(result==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println("element is found");
        }
        
    }
}
