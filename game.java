import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;
import GameSystem;

public class game
{
    public static void main (String[] args)
    {
        GameSystem gameSystem = new GameSystem();

        int turns = 0;
        int iFirstLevel = 0;
        int iSecondLevel = 0;

        Scanner input = new Scanner(System.in);
        System.out.print("Tic-Tac-Toe Game\nPress \'Any Keys\' to Play / Press \'0\' to Close.\t\t\t");
        String choice = input.next();

        int[][] grid = new String[3][3];

        if (!choice.equals("0"))
        {
            System.out.println();

            while(true){
                System.out.println("------ Current Board ------");
                for (int i = 0; i<3; i++){
                    System.out.print("   ");
                    System.out.println(Arrays.deepToString(grid[i]));
                    }
                if (turns%2==0){
                    try{
                        System.out.print("Enter where you'll put your \"X\": ");
                        int answer = input.nextInt();
                        if (answer<0 || answer>=10){
                            System.out.println("Enter from range 1-9.");
                            continue;
                            }
                        }
                        catch(InputMismatchException batcharacters){
                            System.out.println("Please enter a valid area.");
                            input.nextLine();
                            System.out.println();
                            continue;
                        }
                    }
                    else{
                        try{
                        System.out.print("Enter where you'll put your \"O\": ");
                        int answer = input.nextInt();
                        }
                        catch(InputMismatchException batcharacters){
                            System.out.println("Please enter a valid area.");
                            input.nextLine();
                            System.out.println();
                            continue;
                        }
                }

                System.out.println();
                turns += 1;
            }
        }

        input.close();
    }
}
