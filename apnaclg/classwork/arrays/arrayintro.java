import java.util.Scanner;

public class arrayintro {

    public static void main(String[] args) {
        
        System.out.println("enter the marks of the students ");
        int marks[]= new int [100];
         Scanner sc = new Scanner(System.in);

         System.out.println("phys");
         marks[0]=sc.nextInt();
         System.out.println("chem");
         marks[1]=sc.nextInt();
         System.out.println("bio");
         marks[2]=sc.nextInt();

         System.out.println("phys"+marks[0]);
         System.out.println("chem"+marks[1]);
         System.out.println("bio"+marks[2]);

    }

     
}
