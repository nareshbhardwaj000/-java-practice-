import java.util.*;
public class linearsearch {
    public static int lsearch(int arr[], int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
            }
        } 
        return -1;


    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
       
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    int key=10;
    int index=lsearch(arr,key);
    if(index==-1){
        System.out.print("not found ");
    }
    else {
        System.out.print(index);
    }

    }
}
