import java.util.*;
class oddeven
{
 public static void main(String args[])
 {
   int n=0,odd=0,even=0;
   Scanner sc=new Scanner(System.in);
   System.out.println("how many numbers you want to enter?");
   n=sc.nextInt();
   while(n<0 && n>100)
   {
    System.out.println("ERROR!, invalid range");
   }
    while(n>0){
    for(int i=0;i<=n;i++)
    {
     if(i%2==0)
      {
        even++;
       }
      else
      { 
        odd++;
       }
     }
      System.out.println("you entered" +odd + "odd numbers and " +even + "even numbers");
 }
}