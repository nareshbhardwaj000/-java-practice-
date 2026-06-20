import java.util.*;
class Main{
    public static void main(String k[])
    {
        int age =24;
        if (age >=18){
          System.out.println("adult,drive ,vote");
        }
       else if (age>13&&age <18){
          System.out.println("teenage ");
        
        }
        else {
          System.out.println("not adult ");
        }
           /* 
        int a=10;
        int b=5;
        int sum =a+b;
        System.out.println(sum);

Scanner sc= new Scanner(System.in );
  // String input =sc.next();
 //string name =sc.nextLine();
 //int numbe r =sc.nextInt();

//sum by taking input 
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
int b=sc.nextInt();
int sum=a+b;
System.out.println(sum);

//area of a circle 
Scanner sc =new Scanner(System.in);
float rad =sc.nextFloat();
float area = 3.14f * rad *rad;
System.out.println( area);
//sheet 1 ka 1 
Scanner sc=new Scanner(System.in);
int a= sc.nextInt();
int b= sc.nextInt();
int c= sc.nextInt();
float avg=(a+b+c)/3;
System.out.print( avg);
// sheet 1 ka 2
Scanner sc= new Scanner(System.in); 
float r= sc.nextFloat();
double area =3.14* r*r;
System.out.print(area);

//que sheet 1 ka 3
Scanner sc =new Scanner(System.in);
float pen = sc.nextFloat();
float pencil =sc.nextFloat();
float eraser=sc.nextFloat();
double total =(pen+pencil+eraser);
 double gst=(total*18)/100;
 System.out.print(total+gst);

//if else 
int age =24;
if (age >=18){
  System.out.println("adult,drive ,vote");
}
if (age>13&&age <18){
  System.out.println("teenage ");

}
else {
  System.out.println("not adult ");
}
 
  Scanner sc=new Scanner(System.in);
  int a=sc.nextInt();
  
  if(a%2==0){
    System.out.print("even number ");
}
else {
  System.out.print("odd");
}
//tax calculator 

    Scanner sc= new Scanner(System.in);
    int income = sc.nextInt();
    int tax;
    if( income<500000){
      tax=0;
    }
    else if(income >=500000 && income<1000000){
      tax = (int )(income*0.2);

    }
    else {
tax=(int )(income*0.3);
    }
    System.out.print("your tax is "+ tax );
   
    Scanner sc = new Scanner(System.in);
    int a =sc.nextInt();
    int b =sc.nextInt();
    int c =sc.nextInt();
    if((a>=b) && (a>=c)){
      System.out.println( "a is greatest ");
    }
       else if( b>=c){
        System.out.println(" b is greatest");
       }
        else {
          System.out.println("c is greatest");
        }
           
          //even odd by ternary operator 
          int number =4;
          String type =((number %2==0) ? " even" : "odd");
          System.out.println(type);
        // result of passing and fail
          Scanner sc =new Scanner(System.in);
          int marks= sc.nextInt();
          String result = (marks>=33)? "pass": "fail";
      
      System.out.println(result); 
        // switch Statement 
        Scanner sc =new Scanner(System.in );
        int demand =sc.nextInt();
        switch(demand ){
          case 1: System.out.print("  give me samosha ");
               break;
          case 2: System.out.print( " give me petiz ");
               break;
          case 3: System.out.print(" give me maggie ");
               break;
          default : System.out.print("im dreaming");
        }
  /// calculator by switch case 
  Scanner sc =new Scanner(System.in);
  int a=sc.nextInt();
  int b=sc.nextInt();
  char operator =sc.next().charAt(0);
  switch(operator){
    case '+': System.out.println(a+b);
    break;
    case '-': System.out.println(a-b);
    break;
    case '*': System.out.println(a*b);
    break;
    case '/': System.out.println(a/b);
    break;
    case '%': System.out.println(a%b);
    break;
    default: System.out.print("not that sufficient ");

  }
      // number by using do while loop 
      Scanner sc =new Scanner(System.in);
       do{
        int number =sc.nextInt();
        if(number%10 ==0){
          break;
        }
        System.out.print( number );

       }
       while(true );
       
      //star print in triangle 
Scanner sc =new Scanner(System.in);
int n =sc.nextInt();
for(int i =0;i<n;i++){
  for(int j=0;j<=i;j++){
    System.out.print("*");
  }
  System.out.println();
}
 
  // reverse pattern of triangle 
  Scanner sc =new Scanner(System.in);
  int n=sc.nextInt();
  for(int i=1;i<=n;i++){
    for( int j=1;j<=(n-i+1);j++){
      System.out.print("*");
    }
    System.out.println();
  }
    // tringle of numbers 
  Scanner sc =new Scanner(System.in);
  int n=sc.nextInt();
   for(int i=1; i<=n;i++){
    for(int j=1;j<=i;j++){
      System.out.print(j);
    } 
    System.out.println();
   }
    // abcd in increasing order 
    Scanner sc= new Scanner(System.in);
    int n =sc.nextInt();
    char ch = 'A';
    for(int i=0;i<=n;i++){
      for(int j=0;j<=i;j++){
        System.out.print(ch);
        ch++;
      }
      System.out.println();
    }
      */
    }
}
public  static void hollow_rectangle(int n,int m){  

  for(int i=1;i<=n;i++){
    for(int j=1;j<=m;j++){
     if(i==1 ||j==1||i==n||j==m){
    System.out.print("*");
     }
     else {
      System.out.print(" ");
     }
      
    } 
    System.out.println();
  }}
  public static void main(String args []){
    hollow_rectangle(4,4);
  

    }
} 