import java.util.*;
class Buzznummber
{
    public static void main ( String args [])
    {
        int n;
        System.out.println("Enter a number ");
        Scanner obj = new Scanner ( System.in);
        n = obj.nextInt();
        if ( n % 7 == 0 || n % 10 == 7)
        {
            System.out.println(n +  " is a Buzz Number ") ;
        }
        else 
        {
            System.out.println(n +  " is not a Buzz Number ") ;

        }
    }
}