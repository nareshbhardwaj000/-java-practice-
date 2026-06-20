public class isprime {
   /*  public static boolean sprime(int n){
       boolean sprime =true;
       for(int i=2;i<=n-1;i++){
        if(n%i==0 ){
         sprime= false;
         break;
        }

       } 
       return sprime;     */
       //optimize methode 
       public static boolean sprime(int n){
        if(n==2){
            return true;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true ;
       }

    public static void main(String args[]){
        System.out.print(sprime(4));
    }
}
