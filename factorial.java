public class factorial {
    public static int  factorial_function( int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return(f);
    }
    // bionomial cofficient 
    public static int bionomial(int n,int r){
        int n_fact= factorial_function(n);
        int r_fact= factorial_function(r);
        int nmr_fact= factorial_function(n-r);
        int ncr =n_fact/(r_fact*nmr_fact);
      return(ncr);
    }

    public static void main(String args[]){
       System.out.print(bionomial(5,2));
       
       
    }
    
}
