class max
{
    void maximum(int a, int b)
    {
        if(a > b)
            System.out.println("MAX is : " + a);
        else
            System.out.println("MAX is : " + b);
    }

    void maximum(int a, int b, int c)
    {
        int m;

        m = Math.max(Math.max(a, b), c);

        System.out.println("MAX of 3 no: " + m);
    }

    void maximum(double a, double b)
    {
        if(a > b)
            System.out.println("MAX is : " + a);
        else
            System.out.println("MAX is : " + b);
    }

    void maximum(double a, double b, double c)
    {
        double n;

        n = Math.max(Math.max(a, b), c);

        System.out.println("MAX of 3 no: " + n);
    }
}

class max_finder
{
    public static void main(String args[])
    {
        max m1 = new max();

        m1.maximum(10, 20);
        m1.maximum(10, 20, 30);
        m1.maximum(10.4, 8.2);
        m1.maximum(10.3, 5.8, 7.4);
    }
}