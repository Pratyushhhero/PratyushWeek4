import java.util.Scanner;

/**
 * Write a description of class scholarshhippp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scholarshhippp
{
    public static void main(String[] args)
     {
        Scanner Grade=new Scanner (System.in);
        Scanner attendance=new Scanner (System.in);
        Scanner attitude=new Scanner (System.in);
        System.out.print("Enter the grade(range 0.0 to 4.0):");
        float G=Grade.nextFloat();
        System.out.print("Enter the attendance in %:");
        float A=attendance.nextFloat();
        System.out.print("Enter the attitude(1 to 10):");
        float AT=attitude.nextFloat();
        if (G>=3.2)
        {
            if (A>80)
            {
                if (AT<5)
                {
                System.out.println("Scholarship granted!");
                }
                else
                {
                System.out.println("No Scholarship granted due to insufficient attitude score!");
                }
            }
            else
            {
            System.out.println("No Scholarship granted due to insufficient attendance!");
            }
        }    
        else
        {
            System.out.println("No Scholarship granted due to low GPA!");
        }
    }
}