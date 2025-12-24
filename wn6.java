import java.util.Scanner;

/**
 * Write a description of class wn6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class wn6
{
    public static void main(String[] args)
    {
        Scanner mp= new Scanner(System.in);
        System.out.println("Enter the marked price of the product");
        float m=mp.nextFloat();
        Scanner dis=new Scanner(System.in);
        System.out.println("Enter the category");
        char c=dis.next().charAt(0);
        if(c=='A' || c=='a')
        {
             float sp= m-(m*60/100);
             System.out.println("The selling price is" +sp);
        }
        else if(c=='B' || c=='b')
        {
             float sp= m-(m*40/100);
             System.out.println("The selling price is" +sp);    
    }
        else  if(c=='c' || c=='C')
        {
             float sp= m-(m*20/100);
             System.out.println("The selling price is" +sp);
            }
             if(c=='D' || c=='d')
        {
             float sp= m-(m*10/100);
             System.out.println("The selling price is" +sp);

            } 

   }
}