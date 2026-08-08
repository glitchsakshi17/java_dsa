
public class btod{

    public static void binarytodecimal(int binnum){
        
        int power=0;
        int decnum=0;

        while (binnum>0){
            int lastdigit=binnum%10;
            decnum = decnum+lastdigit*((int)(Math.pow(2, power)));

            power++;
            binnum=binnum/10;
        }

        System.out.println("the decimal value is "+decnum);

       
    }
    public static void main(String[] args) {
        binarytodecimal(111);
    }
}