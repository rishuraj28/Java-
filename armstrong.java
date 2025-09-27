import java.util.*;
public class armstrong {
    public static void main(String args[]){
    int n,sum=0,c=0,r;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number");
    n=sc.nextInt();
    while(n>0){
    r=n%10;
    n=n/10;
    sum=sum+r*r*r;
    c++;
    }
    System.out.println(sum);
}
}
