import java.util.Arrays;

public class GameSystem
{
    int[][] grid = new int[3][3];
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

    public boolean addTurn(int state)
    {
        // Add turn states:
        // 1: x
        // 2: o
        // return true if successful, otherwise false

        return false;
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