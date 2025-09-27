public class loop7 {
    public static void main(String args[])
    {
        int i,j,k;
        for(i=1;i<=5;i++)
        {
            for(j=1;j<=5;j++)
            {
                if(i+j>5)
                System.out.print("*");
                else
                    System.out.print(" "); 
            }
            for(k=1;k<=5;k++)
            {
                if(i>k)
                System.out.print("*");
                else
                System.out.print(" ");

            }
            System.out.println(" ");
        }
    }
}
