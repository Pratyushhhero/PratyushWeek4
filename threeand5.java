import java.util.Scanner;

/**
 * Write a description of class threeand5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class threeand5
{
     public static void main(String[]args)
    {
        Scanner number=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=number.nextInt();
        if(n%3==0)
        {
            if(n%5==0){
            System.out.println("Number is divisible by 3 and 5");}
            else{
                System.out.println("Number is divisible by 3 but not by 5");
            }
        }
            else if(n%5==0)
            {
                System.out.println("Divisible by 5 but not by 3");
                               
            }
            else{
                System.out.println("Not divisible by both");
            }
            
            
        
        
        
    }
    

}