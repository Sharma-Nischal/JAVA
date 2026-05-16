import java.util.Scanner;

class compute_ques
{
    public static void main(String args[])
    {
        int isum = 0, osum = 0, num;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many number required:");
        int n = sc.nextInt();

        System.out.print("Enter lower limit:");
        int lower = sc.nextInt();

        System.out.print("Enter upper limit:");
        int upper = sc.nextInt();

        System.out.print("Enter any number inside or outside the given range:");

        for(int i = 0; i < n; i++)
        {
            num = sc.nextInt();

            if(num >= lower && num <= upper)
                isum = isum + num;
            else
                osum = osum + num;
        }

        System.out.print("Sum within range is " + isum);
        System.out.print("\nSum outside range is " + osum);
    }
}