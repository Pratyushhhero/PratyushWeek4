import java.util.Scanner;

/**
 * Write a description of class qn8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qn8
{
    public static void main(String[]args)
    {
        Scanner gpa=new Scanner(System.in);
        System.out.println("Enter the gpa range 0.0-4.0");
        float g= gpa.nextFloat();
        if(g>=0.0 && g<=4.0)
        {
            if(g==4.0 && g>=3.65)
            {
                System.out.println("You got A+");
            }
            else if(g<=3.64 && g>=3.25)
            {
                System.out.println("you got A");
            }
            else if(g<=3.24 && g>=2.8)
            {
                System.out.println("you got B+");
            }
            else if(g<=2.7 && g>=2.2)
            {
                System.out.println("you got B");
            }
            else if(g<=2.1 && g>=1.8)
            {
                System.out.println("you got C+");
            }
            else if(g<=1.79 && g>=1.2)
            {
                System.out.println("you got C");
            }
            else{
                System.out.println("NG aaayooo");
            }
            
        }
        else{
            System.out.println("Not valid input");
        }
        
    }
}