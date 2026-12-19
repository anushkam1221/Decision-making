import java.util.*;
class VoterEligibility
{
    public static void main (String args [])
    {
        int age;
        System.out.println("Enter age");
        Scanner obj = new Scanner (System.in);
        age = obj.nextInt();
        if(age >=18)
        {
            System.out.println("Eligible to vote");

        }
        else 
        {
            System.out.println("not eligible to vote");

        }
    }
}