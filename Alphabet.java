import java.util.*;
class Alphabet
{
    public static void main ( String args [])
    {
        char ch ;
        System.out.println(" Enter a letter ");
        Scanner obj = new Scanner ( System.in );
        ch = obj.next().charAt(0) ;
        if (( ch >= 'A' && ch <= 'Z')||(ch >= 'a' && ch <= 'z'))
        {
            System.out.println( ch + " is a alphabet ");
        }
        else 
        {
            System.out.println( ch + " is not  a alphabet ");

        }
    }
}