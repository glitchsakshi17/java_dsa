import java.util.Scanner;

public class palindrome {
    public static boolean check(String str){
        for(int i=0;i<str.length()/2;i++){
            int n=str.length();
            if(str.charAt(i) !=str.charAt(n-1-i)){
                  return false;
            }
        }
      return true;

    }


    public static void main(String args[]){
        System.out.println("enter a string");
        Scanner sc= new Scanner(System.in);
        String palindrome;//a word that we 
        // read from any direction is same;

        palindrome = sc.next();
       System.out.println( check(palindrome));
    }
    
}
