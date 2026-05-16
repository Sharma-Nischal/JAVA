import java.util.*;

class arops
{
    public static void main(String args[])
    {
        int elm = 0, index = -1, sum = 0;
        int i = 0, j = 0, n = 0, pos = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of element:");

        n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter values:");

        for(i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for(i = 0; i < n; i++)
        {
            sum = sum + a[i];
        }

        System.out.println("Sum is:" + sum);

        System.out.println("-");

        System.out.println("Enter element & position to insert:");

        pos = sc.nextInt();
        int element = sc.nextInt();

        int newar[] = new int[a.length + 1];

        if(pos >= 0 && pos <= n)
        {
            for(i = 0; i < newar.length; i++)
            {
                if(i == pos)
                {
                    newar[i] = element;
                }
                else
                {
                    newar[i] = a[j++];
                }
            }
        }
        else
        {
            System.out.println("Invalid");
        }

        System.out.println("New elements are:");

        for(i = 0; i < newar.length; i++)
        {
            System.out.println(" " + newar[i]);
        }

        System.out.println(
            "To find index position of a given element\n--Enter element to find index position"
        );

        elm = sc.nextInt();

        for(i = 0; i < newar.length; i++)
        {
            if(elm == newar[i])
            {
                index = i;
                break;
            }
        }

        System.out.println(index);

        if(index != -1)
        {
            System.out.println("Element found at:" + index);
        }
        else
        {
            System.out.println("Element not found");
        }
    }
}