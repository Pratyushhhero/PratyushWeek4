import java.util.Scanner;

/**
 * Write a description of class qn7hokikyaho here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qn7hokikyaho
{
    public static void main(String[]args)
    {
        Scanner mp= new Scanner(System.in);
        System.out.println("Enter the marked price of the product");
        float m=mp.nextFloat();
        Scanner dis=new Scanner(System.in);
        System.out.println("Enter the category");
        char c=dis.next().charAt(0);
        float sp;
        switch(c){
            
        case 'A':
        
              sp= m-(m*60/100);
             System.out.println("The selling price is" +sp);
        break;
        
        case 'B':
              sp= m-(m*40/100);
             System.out.println("The selling price is" +sp);    
    break;
      
        case 'C':
              sp= m-(m*20/100);
             System.out.println("The selling price is" +sp);
            break;
        case 'D':
        
              sp= m-(m*10/100);
             System.out.println("The selling price is" +sp);
break;
default:
    {
        System.out.println("Not valid category");
            } 
        }
    }
}