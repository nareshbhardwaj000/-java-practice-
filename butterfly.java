public class butterfly {
    public static void  butterfly_triangle(int n ){
        for(int i=1;i<=n;i++){
            for(int j=1; j<=i;j++){
                System.out.print("kajal ");
            }
             for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
             }
             for(int j=1;j<=i;j++){
                System.out.print("kajal");
             } 
             System.out.println();
        }
        for(int i=n;i>=1;i-- ){
            for(int j=1;j<=i;j++){
                System.out.print("kajal");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            for( int j=1;j<=i;j++){
                System.out.print("kajal");
            }
            System.out.println();
        }
       

    }
    public static void main(String args[]){
        butterfly_triangle(4);
    }
}
