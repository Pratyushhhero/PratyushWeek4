import java.util.Scanner;

/**
 * Write a description of class div3or5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class div3or5
{
    public static void main(String[]args)
    {
        Scanner number=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=number.nextInt();
        if(n%3==0 && n%5==0)
        {
            System.out.println("Number is divisible by 3 and 5");
        }
        else
        {
            System.out.println("Number is not divisible by either 3 and 5 ");
        }
    }
}