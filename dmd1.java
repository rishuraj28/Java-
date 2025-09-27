class Super{
    public void display()
    {
        System.out.println("hello");
    }
    
}
class Sub extends Super{
    public void display()
    {
        System.out.println("welcome hello");
    }
}
 class dmd1
 {
    public static void main(String args[])
     {
        Super s=new Sub();
        s.display();
     }
}