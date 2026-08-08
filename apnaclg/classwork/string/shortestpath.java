//there given a route containing 4 direction (E,W,N,S)
//find the shortest path to reach destination.
//WNEENESENNN
import java.util.Scanner;

public class shortestpath {
    public static float direction(String str){
       int y=0;
       int x=0;
       for(int i=0;i<str.length();i++){
          if(str.charAt(i)=='N' || str.charAt(i)=='n'){
              y++;
          }
           if(str.charAt(i)=='s' || str.charAt(i)=='S'){
              y--;
          }
           if(str.charAt(i)=='E' || str.charAt(i)=='e'){
              x++;
          }
           if(str.charAt(i)=='W' || str.charAt(i)=='w'){
              x--;
          }
        }
        int x2=x*x;
        int y2=y*y;
            
        return (float)Math.sqrt(x2+y2);
        
    }
    public static void main(String args[]){
        System.out.println("enter the directions");

    Scanner sc=new Scanner(System.in);
    String direction;
    direction=sc.next();

    System.out.println (direction(direction));
}
}
