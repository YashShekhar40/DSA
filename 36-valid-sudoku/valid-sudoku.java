class Solution {
    public boolean isValidSudoku(char[][] board) 
    {
        boolean[] ind = new boolean[10];
        boolean[][] boxes = new boolean[10][10];
        
        //row wise
        for (int i = 0; i < 9; ++i)
        {
            ind = new boolean[10];
            for (int j = 0; j < 9; ++j)
            {
                int boxIndex = (i / 3) * 3 + (j / 3);
                if (board[i][j] == '.')
                {
                    continue;
                }
                int curr = board[i][j] - '0';
                System.out.println(curr);

                if (ind[curr] == false)
                {
                    ind[curr] = true;
                }

                else
                {
                    return false;
                }

                if (boxes[boxIndex][curr])
                {
                    return false;
                }
                boxes[boxIndex][curr] = true;
            }

        }
        
        //column wise

        for (int i = 0; i < 9; ++i)
        {
            ind = new boolean[10];
            for (int j = 0; j < 9; ++j)
            {
                if (board[j][i] == '.')
                {
                    continue;
                }
                int curr = board[j][i] - '0';

                if (ind[curr] == false)
                {
                    ind[curr] = true;
                }

                else
                {
                    return false;
                }
            }

        }

        return true;

    }
}