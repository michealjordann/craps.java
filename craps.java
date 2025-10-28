import java.util.Scanner;
public class craps
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       int side = (int) (Math.random()*7);
            if (side == 0)
            {
                side += 1;
            }
        else if (side == 1)
            {
                System.out.println("---------");
                System.out.println("|       |");
                System.out.println("|   0   |");
                System.out.println("|       |");
                System.out.println("---------");
            }
        else if (side == 2)
            {
                System.out.println("---------");
                System.out.println("| 0     |");
                System.out.println("|       |");
                System.out.println("|     0 |");
                System.out.println("---------");
            }
            else if (side == 3)
            {
                System.out.println("---------");
                System.out.println("| 0     |");
                System.out.println("|   0   |");
                System.out.println("|     0 |");
                System.out.println("---------");
            }
            else if (side == 4)
            {
                System.out.println("---------");
                System.out.println("| 0   0 |");
                System.out.println("|       |");
                System.out.println("| 0   0 |");
                System.out.println("---------");
            }
            else if (side == 5)
            {
                System.out.println("---------");
                System.out.println("| 0   0 |");
                System.out.println("|   0   |");
                System.out.println("| 0   0 |");
                System.out.println("---------");
            }
            else if (side == 6)
            {
                System.out.println("---------");
                System.out.println("| 0   0 |");
                System.out.println("| 0   0 |");
                System.out.println("| 0   0 |");
                System.out.println("---------");
            }
    
    }
        
}
