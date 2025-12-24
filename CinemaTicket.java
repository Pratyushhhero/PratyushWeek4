import java.util.Scanner;

/**
 * Write a description of class CinemaTicket here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CinemaTicket
{
    public static void main(String[] args){
        Scanner ticket=new Scanner(System.in);
        int bPrice=0;
        double fPrice=0;
        System.out.print("Enter age group (child/adult/senior):");
        String AG=ticket.next();

        switch(AG){
            case "child":
            case "Child":
                bPrice=150;
                break;
            case "adult":
            case "Adult":
                bPrice=250;
                break;
            case "senior":
            case "Senior":
                bPrice=200;
                break;
            default:
                System.out.println("Invalid age group!");
        }

        System.out.print("Enter movie language (nepali/hindi/english):");
        String lng=ticket.next();

        switch(lng){
            case "nepali":
            case "Nepali":
                bPrice+=0;
                break;
            case "hindi":
            case "Hindi":
                bPrice+=50;
                break;
            case "english":
            case "English":
                bPrice+=100;
                break;
            default:
                System.out.println("Invalid movie language!");
        }
        fPrice=bPrice;
        System.out.print("Are you a student? (yes/no):");
        String std=ticket.next();
        if(std.equals("yes") || std.equals("Yes")) fPrice-=fPrice*0.20;
        System.out.print("Is it a festival day? (yes/no):");
        String fest=ticket.next();
        if(fest.equals("yes") || fest.equals("Yes")) fPrice-=fPrice*0.15;
        System.out.println("Final Ticket Price: Rs."+(int)fPrice);
    
}
}