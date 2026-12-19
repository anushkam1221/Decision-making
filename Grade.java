import java.util.*;
class grade
{
    public static void main ( String args [])
    {
        int marks ;
        System.out.println("Enter marks");
        Scanner obj = new Scanner ( System.in);
        marks = obj.nextInt();
        if (marks >= 90)
        {
            System.out.println(" A grade ");
        }
        else if (marks >= 80)
        {
            System.out.println(" B grade ");
        }
        else if ( marks >= 70 )
        {
            System.out.println(" C grade ");
        }
        else if ( marks >= 60 )
        {
            System.out.println(" D grade ");
        }
        else if ( marks >= 35 )
        {
            System.out.println(" E grade ");
        }
        else 
        {
            System.out.println(" Fail ");
        }

    }
}