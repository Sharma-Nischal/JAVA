class cuboid
{
    int length, breadth, height;

    cuboid()
    {
        length = breadth = height = 0;
    }

    cuboid(int l, int b, int h)
    {
        this.length = l;
        this.breadth = b;
        this.height = h;
    }

    void display()
    {
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Height = " + height);
    }
}

class splcube extends cuboid
{
    int weight;

    splcube(int length, int breadth, int height, int weight)
    {
        super(length, breadth, height);

        this.weight = weight;
    }

    void display_cuboid()
    {
        display();

        System.out.println("Weight = " + weight);
    }
}

class main_cuboid
{
    public static void main(String args[])
    {
        splcube a = new splcube(10, 20, 30, 54);

        a.display_cuboid();
    }
}