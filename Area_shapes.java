import java.util.Scanner;

abstract class shape
{
    int a, b;

    abstract void print_area();
}

class rectangle extends shape
{
    void print_area()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Length of the rectangle:");
        a = sc.nextInt();

        System.out.println("Breadth of rectangle:");
        b = sc.nextInt();

        System.out.println("Area of rectangle: " + (a * b));
    }
}

class triangle extends shape
{
    void print_area()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Base of the triangle:");
        a = sc.nextInt();
        System.out.println("Height of triangle:");
        b = sc.nextInt();
        System.out.println("Area of triangle: " + (0.5 * a * b));
    }
}

class square extends shape
{
    void print_area()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Value of side:");
        a = sc.nextInt();
        System.out.println("Area of square: " + (a * a));
    }
}

class main_shape
{
    public static void main(String args[])
    {
        rectangle r = new rectangle();
        r.print_area();
        triangle t = new triangle();
        t.print_area();
        square s = new square();
        s.print_area();
    }
}