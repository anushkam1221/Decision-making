import java.util.*;
class Twonocomparison
{
    public static void main ( String args [])
    {
        int x,y;
        System.out.println("Enter two numbers");
        Scanner obj = new Scanner (System.in);
        x= obj.nextInt();
        y= obj.nextInt();
        if (x>y)
        {
            System.out.println( x + "is greater");
        }
        else 
        {
            System.out.println( y + "is greater");
        }
    }
}