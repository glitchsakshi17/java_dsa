public class decitobin {
     
    public static void decimaltobinary(int decinum){
        int power=0;
        int binnum=0;

        while(decinum>0){
           int rem=decinum%2;
           binnum= binnum+ (rem*(int)(Math.pow(2, power)));

           power++;
           decinum=decinum/2;

        }

        System.out.println("the decimal value is "+binnum);


    }
    public static void main(String[] args) {
        decimaltobinary(7);
    }
    
}
