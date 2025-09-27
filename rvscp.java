public class rvscp {
    
        public static void main(String args[])
        {
            int a[]={1,2,3,4};
            int b[]=new int[a.length];
            int i,j;
            for(i=0;i<a.length;i++)
            {
                b[i]=a[a.length-i-1];
            }
            System.out.println("elements in arr1");
            for(i=0;i<a.length;i++)
            {
               System.out.println(a[i]+" ");
            }
            System.out.println("elements in arr2 after copying from arr1");
            for(i=0;i<b.length;i++)
            {
               System.out.println(b[i]+" ");
            }
        }
    }
