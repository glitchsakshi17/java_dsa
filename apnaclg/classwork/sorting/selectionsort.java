
public class selectionsort {
    public static void selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int min=arr[i];
            for(int j=0;j<arr.length;j++){
              if(arr[i]>arr[j]){
                min=arr[j];
              }

            }
            int temp=min;
            min=arr[i];
            arr[i]=temp;
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(+arr[i]);
        }
    }
    public static void main(String args[]){
        System.out.println("enter the length of the array");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements of the array");
            for (int i=0;i<n;i++){
                arr[i]=sc.nextInt();
         
            }
        selectionSort(arr);
        printarr(arr);
    }
    
}
