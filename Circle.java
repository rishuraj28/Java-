public 
lass Circle {
    double radius;

    double area()
    {
        return Math.PI*radius*radius;
    }

    double circumference()
    {
        return Math.PI*2*radius;
    }
    public static void main(String args[])
    {
        Circle c1=new Circle();
        c1.radius=7;
        System.out.println("Area of circle"+c1.area());
        System.out.println("perimeter of circle"+c1.circumference());

    }
}
