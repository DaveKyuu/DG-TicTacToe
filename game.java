import java.util.Scanner;
import java.util.InputMismatchException;

public class game
{
    public static void main (String[] args)
    {
        GameSystem gameSystem = new GameSystem();
        int movecount = 0;
        Scanner input = new Scanner(System.in);
        System.out.print("Tic-Tac-Toe Game\nPress \'Any Keys\' to Play / Press \'0\' to Close.\t\t\t");
        String choice = input.next();

        if (choice.equals("0"))
            gameSystem.exit();

        // Game loop
        while (!gameSystem.shouldExit())
        {
            gameSystem.printGrid();

            if(gameSystem.checkWinner(gameSystem.grid)==1){
                System.out.println("X is the winner!");
                break;
            }
            else if(gameSystem.checkWinner(gameSystem.grid)==2){
                System.out.println("O is the winner!");
                break;
            }
            else if (movecount==8 && gameSystem.checkWinner(gameSystem.grid)==0){
                System.out.println("The game is draw!");
                break;
            }
            try {
                System.out.print("Enter where you'll put your \"" + gameSystem.getCurrentTurn() + "\": ");
                int answer = input.nextInt();
                if (answer <= 0 || answer >= 10)
                {
                    System.out.println("Enter from range 1-9.");
                    continue;
                }
                if (gameSystem.addTurn(answer)==false){
                    System.out.println("\nSlot already occupied");
                    continue;
                }
            } catch(InputMismatchException batcharacters) {
                System.out.println("Please enter a valid area.");
                input.nextLine();
                System.out.println();
                continue;
            }

            if(gameSystem.checkWinner(gameSystem.grid)==1){
                gameSystem.printGrid();
                System.out.println("X is the winner!");
                break;
            }
            else if(gameSystem.checkWinner(gameSystem.grid)==2){
                gameSystem.printGrid();
                System.out.println("O is the winner!");
                break;
            }
            else if (movecount==8 && gameSystem.checkWinner(gameSystem.grid)==0){
                gameSystem.printGrid();
                System.out.println("The game is draw!");
                break;
            }

            movecount++;
            gameSystem.setNextTurn();
            System.out.println();
        }

        input.close();
    }
}
