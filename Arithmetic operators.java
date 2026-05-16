import java.util.Scanner;

class cmd_op
{
    public static void main(String args[])
    {
        int n = args.length;
        int max, min, sum = 0, i;
        float avg;

        while(true)
        {
            System.out.println("1-SUM");
            System.out.println("2-AVG");
            System.out.println("3-MIN");
            System.out.println("4-MAX");
            System.out.println("5-EXIT");

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter your choice");
            int ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    for(i = 0; i < n; i++)
                    {
                        sum = sum + Integer.parseInt(args[i]);
                    }

                    System.out.println("Sum is " + sum);
                    break;

                case 2:
                    for(i = 0; i < n; i++)
                    {
                        sum = sum + Integer.parseInt(args[i]);
                    }

                    avg = sum / n;

                    System.out.println("Average is " + avg);
                    break;

                case 3:
                    min = Integer.parseInt(args[0]);

                    for(i = 0; i < n; i++)
                    {
                        if(min > Integer.parseInt(args[i]))
                        {
                            min = Integer.parseInt(args[i]);
                        }
                    }

                    System.out.println("Minimum no is " + min);
                    break;

                case 4:
                    max = Integer.parseInt(args[0]);

                    for(i = 0; i < n; i++)
                    {
                        if(max < Integer.parseInt(args[i]))
                        {
                            max = Integer.parseInt(args[i]);
                        }
                    }

                    System.out.println("Maximum no is " + max);
                    break;

                case 5:
                    System.out.println("Exited");
                    break;
            }
        }
    }
}