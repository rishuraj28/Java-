//import java.util.*;
public class method1 {

     static void  update(int a[])
     {
        a[0]=25;
     }
       public static void main(String args[])
       {
        //int  a[]=new int[10];
       // Scanner sc= new Scanner(System.in);
       // System.out.println("enter the numbers in an array");
       int a[]={1,2,3,46,7};
       for(int x:a)
       {
        System.out.print(x + ",");
        System.out.print(" ");
       }
       
       // a[10]=sc.nextInt();
        update(a);
        System.out.println("After updation the data will be:");
        for(int x:a)
       {
        System.out.print(x + ",");
        System.out.print(" ");
       }
       }
    
}
