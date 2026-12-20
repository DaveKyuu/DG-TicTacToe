import java.util.Arrays;

public class GameSystem
{
    int[][] grid = new int[3][3];
    char currentTurn = 'X';
    boolean exitValue = false;

    public void printGrid()
    {
        System.out.println("------ Current Board ------");

        for (int i = 0; i < 3; i++)
        {
            System.out.print("   ");
            System.out.println(Arrays.toString(grid[i]));
        }
    }

    public boolean addTurn(int position)
    {
        int secondLevel = (position%3>0)?(position%3)-1:2;
        int firstLevel = ((position-secondLevel)/3>0)?((position-secondLevel)/3):0;
        if (currentTurn=='X' && grid[firstLevel][secondLevel]==0){
            grid[firstLevel][secondLevel] = 1;
            return true;
        }
        else if (currentTurn=='O' && grid[firstLevel][secondLevel]==0){
            grid[firstLevel][secondLevel] = 2;
            return true;
        }
        return false;
    }

    public char getCurrentTurn()
    {
        return currentTurn;
    }

    public void setNextTurn()
    {
        if (currentTurn == 'X')
        {
            currentTurn = 'O';
        }
        else
        {
            currentTurn = 'X';
        }
    }

    public void clear(int[][] grid)
    {
        // clear grid
    }

    public int checkWinner(int[][] grid)
    {
        // return 0 no winner
        // return 1 player 1 win
        // return 2 player 2 win

        return 0;
    }

    public void exit()
    {
        exitValue = true;
    }

    public boolean shouldExit()
    {
        return exitValue;
    }
}
