import java.util.*;
public class table {
    public static void main(String args[]){
        int n,i,t;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number you want the table:");
        n=sc.nextInt();
        for(i=1;i<=10;i++)
        {
            System.out.println(n+"*"+i+"="+n*i);
        }

    }
}
