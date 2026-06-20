public class decimaltobinary {
    public static void dectobin(int n){
         int mynum =n;
        int finalnum=0;
        int pow=0;
        while(n>0){
            int rem=n%2;
            finalnum=finalnum+(rem*(int)Math.pow(10,pow));
            pow++;
            n=n/2;
        }
        System.out.print(  " binary of "+mynum+"="+finalnum);

    }
    public static void main(String k[]){
        dectobin(5);
    }
    
}
