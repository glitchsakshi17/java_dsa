import java.util.Scanner;

public class reversearr {
    public static void rev(int arr[]){
              int first=0;
              int last=arr.length-1;
              while(first<last){
                int temp=arr[first];
                arr[first]=arr[last];
                arr[last]=temp;

                first++;
                last--;
              }

    }
    public static void main(String[] args) {
        System.out.println("enter the length of an array");
         Scanner sc= new Scanner(System.in);
        int n =sc.nextInt();

        int arr[]=new int[n];

        System.out.println("enter the elements of the array");
        for(int i=0;i<=n-1 ;i++){
            arr[i]=sc.nextInt();
        }


        rev(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
                System.out.println();
      




    }
}

