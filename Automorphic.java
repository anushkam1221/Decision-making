import java.util.Scanner;
class Automorphic
{
    public static void main ( String args [])
    {
        int n , sq ;
        System.out.println(" Enter a number ");
        Scanner obj = new Scanner (System.in);
        n = obj.nextInt();
        sq = n*n ;
        if ( sq % 10 == n || sq % 100 == n)
        {
            System.out.println(n + " is a Automorphic number");
        }
        else 
        {
            System.out.println(n + " is  not a Automorphic number");

        }
    }
}