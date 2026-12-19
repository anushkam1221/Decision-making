import java.util.*;
class positiveornegative
{
    public static void main (String args [])
    {
        int n;
        System.out.println("Enter a number");
        Scanner obj = new Scanner (System.in);
        n = obj.nextInt();
        if (n > 0)
        {
            System.out.println("The number is positive");
        }
       else if (n < 0)
        {
            System.out.println("The number is negative");
        }
        else
        {
            System.out.println("The number is zero");
        }
    }
}