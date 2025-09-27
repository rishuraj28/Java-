//import java.lang.*;
//import java.util.*;
public class arrbubble {
    public static void main(String args[])
    {
        int[] a={2,5,7,8,9};
        int t,j,temp;
        boolean swapped;
        for(int i=0;i<a.length-1;i++)
        {
            swapped=false;
            for( j=0;j<a.length-1;i++)
            {
                if(a[j]>a[j+1])
                {
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    swapped=true;
                }
            }
            if(!swapped)
            break;
        }
        for(int x:a)
        {
            System.out.print("x");
            System.out.print(" ");

        }
        
    }
}

    
        
