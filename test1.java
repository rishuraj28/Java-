class Rectangle { 
    private int length;
    private int breadth;

    int getLength()
    {
        return length;
    }
    void setLength(int l)
    {
        if(l>0)
        length=l;
        else
        length=0;
    }
    int getBreadth()
    {
        return breadth;
    }
    void setBreadth(int b)
    {
        if(b>0)
        breadth=b;
        else
        breadth=0;
    }
    int area()
    {
        return length*breadth;
    }
    int perimeter()
    {
        return 2*length*breadth;
    }
}

  public class test1
 {
    public static void main(String args[])
    {
        Rectangle r=new Rectangle();
        r.setLength(10);
        r.setBreadth(5);
        System.out.println("Area:"+r.area());
        System.out.println("perimeter:"+r.perimeter());
    }
 }

