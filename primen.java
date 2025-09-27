import java.util.*;
class primen
{
 public static void main(String args[])
 {
  int f=0;
  int n,i,k,n1,n2;
  Scanner sc=new Scanner(System.in);
  System.out.println("enter first number");
  n1=sc.nextInt();
  System.out.println("enter second number");
  n2=sc.nextInt();
  for(i=n1;i<=n2;i++)
  { 
    f=0;
    n=i;
    for(k=2;k<=n/2;k++)
    {     
     if(n%k==0)
     {
      f=1;
      break;
     }
   }
    if(f==0)
     System.out.println(" NUmber is prime "+n);
    }
  }
} 
       