import java.util.*;
class ThreeNoComparison
{
    public static void main ( String args[])
    {
        int x, y,z;
        System.out.println("Enter three numbers ");
        Scanner obj = new Scanner ( System.in);
        x=obj.nextInt();
        y=obj.nextInt();
        z=obj.nextInt();
        if (x > y && x > z)
        {
            System.out.println(x + " is grater ");
        }
        else if ( y > x && y > z)
        {
            System.out.println(y + " is grater ");
        }
        else if ( z > x && z > y)
        {
            System.out.println(z + " is grater ");
        }
        else 
        {
            System.out.println( " All are equal ");
        }
    }
}