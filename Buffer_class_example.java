import java.util.*;

class pcodes
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter initial product code:");
        StringBuffer pcode = new StringBuffer(sc.nextLine());
        System.out.println("Enter batch number:");
        String batch = sc.nextLine();
        pcode.append(batch);
        System.out.println("Appended code is:" + pcode);
        System.out.println("-----");
        System.out.println("Enter position:");
        int poss = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter category:");
        String cat = sc.nextLine();
        pcode.insert(poss, cat);
        System.out.println("New product code:" + pcode);
        System.out.println("-----");
        System.out.println("Old length:" + pcode.length() + " code:" + pcode);
        System.out.println("Enter new length of pcode:");
        int nl = sc.nextInt();
        pcode.setLength(nl);
        System.out.println("New length:" + pcode.length() + " code:" + pcode);
        System.out.println("-----");
        System.out.println("Enter position to modify:");
        int mpos = sc.nextInt();
        System.out.println("Enter new character:");
        char ch = sc.next().charAt(0);
        pcode.setCharAt(mpos, ch);
        System.out.println("New product code:" + pcode);
    }
}