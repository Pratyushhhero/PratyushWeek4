import java.util.Scanner;

/**
 * Write a description of class oddeven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class oddeven
{
    public static void main(String[]args)
    {
        Scanner number=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=number.nextInt();
        if(n%2==0)
        {
            System.out.println("Number is even");
        }
        else
        {
            System.out.println("Number is odd");
        }
        
    }
    
}