import java.util.*;
public class Classname {
    // public static void main(String args[]){
    //     ArrayList<Integer> list= new ArrayList<>();
    //     list.add(1);
    //      list.add(2);
    //       list.add(6);
    //        list.add(8);
    //         list.add(9);
            // int idx1=1 , idx2=3;
            // swap(list ,idx1,idx2);
            // System.out.print(list);
// System.out.print( list.get(2));
// System.out.print( list.contains(2));
// for(int i=0;i< list.size();i++){
//     System.out.print( list.get(i) +" ");
// }
//  reverse of an arrayList
// for(int i=list.size()-1;i>=0;i--){
//     System.out.print(list.get(i) + " ");
// }

//  maximum in arraylist
  // int max=Integer.MIN_VALUE;
  // for(int i=0;i<list.size();i++){
  //   if(max<list.get(i)){
  //       max=list.get(i);
  //   }
  // } 
  // System.out.print( "max element is "+    max);
 
    // }
    // swap an arraylist
 //   .....................................................................
    //  public static void swap(ArrayList<Integer> list,int idx1, int idx2 ){
    
    // int temp= list.get(idx1);
    // list.set(idx1,list.get(idx2));
    // list.set( idx2,temp);


//      Collections.sort(list) ;
//      System.out.println(list);// asceding order
//      Collections.sort(list,Collections.reverseOrder());
//      System.out.print(list);
//    }


//   ArrayList<ArrayList<Integer>> mainlist= new ArrayList<>();
// ArrayList<Integer> list1 = new ArrayList<>();
// list1.add(1); list1.add(3);
// mainlist.add(list1);
// ArrayList<Integer> list2= new ArrayList<>();
// list2.add(4); list2.add(6);
// mainlist.add(list2);  
// for(int i=0;i<mainlist.size();i++){
//   ArrayList<Integer> currList= mainlist.get(i);
//   for(int j=0;j<currList.size();j++){
// System.out.print(currList.get(j));
//   }
//   System.out.println();
 
// public static  boolean pairsum1( ArrayList<Integer> list, int target ){
//   int lp=0;
//   int rp=list.size()-1;
//   while (lp != rp ){
//     if (list.get(lp)+list.get(rp)==target){
//       return true;

//     }
//     if (list.get(lp)+ list.get(rp)<target){
//       lp++;
//     }
//     else 
//     {
//       rp--;
//     }
//   }
//   return false;  
// }
 public static void main(String args []){
 ArrayList<Integer> list= new ArrayList<>();
 list.add(2);
 list.add(4);
 list.add(6);
 list.add(8);
 list.add(9);
 list.add(3);
 list.add(1);
//  int target= 5;
//  System.out.print(pairsum1( list, target));

 }
}


  
 