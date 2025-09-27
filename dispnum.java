import java.util.*;
public class dispnum {
  public static void main(String args[])
  {
    int n,r;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number to display");
    n=sc.nextInt();
    while(n>0)
    {
    r=n%10;
    n=n/10;
    System.out.println(""+r);
    }
  }  
}
