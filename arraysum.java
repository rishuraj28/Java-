import java.util.*;
public class arraysum {
    public static void main(String args[])
    {
        int a[]=new int[10];
        int i,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the numbers of array");
        for(i=0;i<10;i++){
         a[i]=sc.nextInt();
        }
        for(i=0;i<10;i++){
            sum=sum+a[i];
           
        }
        System.out.print("sum is:"+sum);
    
    }
}
