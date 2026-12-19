import java.util.*;
class OddorEven
{
   public static void main (String args[])
   {
    int n;
    System.out.println("Enter a number");
    Scanner obj = new Scanner(System.in);
    n = obj.nextInt();
    if (n % 2 ==0)
    {
      System.out.println("The number is even");
    }
    else 
    {
      System.out.println("The number is odd");
    }
   } 
}