import java.util.*;

class stringop
{
    public static void main(String args[])
    {
        int ch = 0;
        int start = 0;
        int end = 0;

        String portion;

        Scanner sc = new Scanner(System.in);
        String str = new String();

        System.out.println("Enter a string:");

        str = sc.nextLine();

        while(ch != 4)
        {
            System.out.println(
                "1-Search \n2-Reverse \n3-Extract portion \n4-Exit\nEnter your option:"
            );

            ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.println("Enter to search:");

                    String sesrt = sc.next();

                    int index = str.indexOf(sesrt);

                    if(index != -1)
                    {
                        System.out.println("Element is found");
                    }
                    else
                    {
                        System.out.println("Not found");
                    }
                    break;
                case 2:
                    String rev = "";

                    for(int i = str.length() - 1; i >= 0; i--)
                    {
                        rev = rev + str.charAt(i);
                    }

                    System.out.println("Reversed String:" + rev);

                    if(str.equals(rev))
                    {
                        System.out.println("Its palindrome");
                    }
                    else
                    {
                        System.out.println("Not Palindrome");
                    }
                    break;
                case 3:
                    System.out.println("Enter starting string position:");

                    start = sc.nextInt();

                    System.out.println("Enter ending position");

                    end = sc.nextInt();

                    if(start > 0 && end < str.length() && start < end)
                    {
                        portion = str.substring(start, end);

                        System.out.println("Extracted portion:" + portion);
                    }
                    else
                    {
                        System.out.println("Outside of the range");
                    }
                    break;
                case 4:
                    System.out.println("Exited");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}