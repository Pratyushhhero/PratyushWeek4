import java.util.Scanner;

/**
 * Write a description of class papersize here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class papersize
{
    public static void main(String[] args)
    {
        Scanner paper=new Scanner(System.in);
        System.out.print("Enter paper size (A0 to A5):");
        String size=paper.next();
        switch(size)
        {
            case "A0":
                System.out.println("A0:841x1189mm(33.1x46.8inches)");
                break;
            case "A1":
                System.out.println("A1:594x841mm(23.4x33.1inches)");
                break;
            case "A2":
                System.out.println("A2:420x594mm(16.5x23.4inches)");
                break;
            case "A3":
                System.out.println("A3:297x420mm(11.7x16.5inches)");
                break;
            case "A4":
                System.out.println("A4:210x297mm(8.3x11.7inches)");
                break;
            case "A5":
                System.out.println("A5:148x210mm(5.8x8.3inches)");
                break;
            default:
                System.out.println("Invalidpapersize!");
                return;
        }
    }
}