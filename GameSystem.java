public class GameSystem
{
    private int[][] grid = new int[3][3];
    private int moveCount = 0;
    private char currentTurn = 'X';
    private boolean exitValue = false;

    public void printGrid()
    {
        System.out.print("------ Current Board ------\n\n");

        for (int i = 0; i < 5; i++)
        {
            if (i % 2 == 1)
            {
                System.out.println("---+---+---");
                continue;
            }

            System.out.print(' ');

            for (int j = 0; j < 5; j++)
            {
                if (j % 2 == 0)
                {
                    if (grid[i / 2][j / 2] == 0)
                        System.out.print(i / 2 * 3 + 1 + j / 2);
                    else
                        System.out.print(grid[i / 2][j / 2] == 1 ? 'X' : 'O');

                    continue;
                }

                System.out.print(" | ");
            }

            System.out.print('\n');
        }

        System.out.print('\n');
    }

    public boolean addTurn(int position)
    {
        int secondLevel = (position%3>0)?(position%3)-1:2;
        int firstLevel = ((position-secondLevel)/3>0)?((position-secondLevel)/3):0;

        if (grid[firstLevel][secondLevel] != 0)
            return false;

        grid[firstLevel][secondLevel] = currentTurn == 'X' ? 1 : 2;
        moveCount++;

        return true;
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

    public int checkWinner(){
        for (int i=0; i<3; i++){
            if((grid[i][0] == 1 && grid[i][1] == 1 && grid[i][2]==1)
            ||(grid[0][i] == 1 && grid[1][i] == 1 && grid[2][i]==1)){
                return 1;
            }
            if((grid[i][0] == 2 && grid[i][1] == 2 && grid[i][2]==2)
            ||(grid[0][i] == 2 && grid[1][i] == 2 && grid[2][i]==2)){
                return 2;
            }
        }
        if((grid[0][0] ==2 && grid[1][1] ==2 && grid[2][2] ==2)
            ||(grid[2][0] ==2 && grid[1][1] ==2 && grid[0][2] ==2)){
            return 2;
        }
        if((grid[0][0] ==1 && grid[1][1] ==1 && grid[2][2] ==1)
            ||(grid[2][0] ==1 && grid[1][1] ==1 && grid[0][2] ==1)){
            return 1;
        }

        if (moveCount == 9)
            return 3;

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
