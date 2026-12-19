import java.util.*;
class vowels
{
    public static void main ( String args [])
    {
        char x;
        System.out.println("Enter a character");
        Scanner obj = new Scanner (System.in);
        x = obj.next().charAt(0);
        if (x == 'A' || x == 'E'|| x == 'I'|| x == 'O' || x == 'U' ||
         x == 'a' || x == 'e' || x == 'i' || x == 'o' || x == 'u')
         {
            System.out.println(x +  " is a vowel");
         }
         else 
         {
            System.out.println(x + " is not a vowel");
         }
    }
}