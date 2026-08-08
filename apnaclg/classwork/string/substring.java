import java.util.Scanner;
public class substring {

    public static String subele(String str,int si,int ei){
               String substr= "";
               for(int i=si;i<ei;i++){
                 substr+=str.charAt(i);
               }
              return substr;
    }

public static void main(String[] args) {
        
        System.out.println("enter a string");
        Scanner sc=new Scanner(System.in);
        String str;
        str=sc.next();
        System.out.println("enter the start index of the string ");
        int si=sc.nextInt();
        System.out.println("enter the ending element of the string");
        int ei=sc.nextInt();

    System.out.println(subele(str,si,ei));

}
}
    
    

