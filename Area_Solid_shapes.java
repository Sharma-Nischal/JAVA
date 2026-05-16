import java.util.*;
interface area
{
    static final double pi = 3.14;
    void findarea();
}
class sphere implements area
{
    Scanner sc = new Scanner(System.in);
    public void findarea()
    {
        System.out.println("ENTER RADIUS OF SPHERE:");
        double sr = sc.nextFloat();
        double sa = 4 * pi * sr * sr;
        System.out.println("Area of sphere:" + sa);
    }
}
class circlearea implements area
{
    Scanner sc = new Scanner(System.in);
    public void findarea()
    {
        System.out.println("ENTER RADIUS OF CIRCLE:");
        double cr = sc.nextFloat();
        double ca = pi * cr * cr;
        System.out.println("Area of circle:" + ca);
    }
}
class main_area
{
    public static void main(String args[])
    {
        sphere ob2 = new sphere();
        ob2.findarea();
        circlearea ob = new circlearea();
        ob.findarea();
    }
}