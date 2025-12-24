import java.util.Scanner;

/**
 * Write a description of class passfail here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class passfail
{
    public static void main(String[]args)
    {
        Scanner grade=new Scanner(System.in);
        System.out.println("Enter your marks here");
        float m=grade.nextFloat();
        if(m>=40)
        { System.out.println("Congratulations you passed");}
            else
            {
                System.out.println("You failed");
                
            
        }
        
    }
}