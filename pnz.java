import java.util.Scanner;

/**
 * Write a description of class pnz here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class pnz
{
     public static void main(String[]args)
    {
        Scanner number=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=number.nextInt();
        if(n>0)
        {
            System.out.println("Number is positive");
        }
        else if(n<0)
        {
            System.out.println("Number is negative");
        }
        else
        {
            System.out.println("Zeroooo");
        
    }
}
    

}