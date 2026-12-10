class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<board.length;i++)
        {
            HashSet<Character> set = new HashSet<>();
            for(int j=0;j<board.length;j++)
            {
     if(!set.contains(board[i][j]) && (board[i][j]>='1' && board[i][j]<='9'))
                {
                    set.add(board[i][j]);
                }
                else
                {
                    if(board[i][j]=='.')
                    {
                        continue;
                    }
                    else
                    {
                        return false;
                    }
                }
            }
        }

         for(int i=0;i<board.length;i++)
        {
            HashSet<Character> set1 = new HashSet<>();
            for(int j=0;j<board.length;j++)
            {
            if(!set1.contains(board[j][i]) && (board[j][i]>='1' && board[j][i]<='9'))
                {
                    set1.add(board[j][i]);
                }
                else
                {
                    if(board[j][i]=='.')
                    {
                        continue;
                    }
                    else
                    {
                        return false;
                    }
                }
            }
        }
        boolean val = true;
       
        int k=0;
    while(k<=board.length-3)
    {
      for(int i=0;i<=board.length-3;i+=3)
      {
         val &=isLoop(k,i,i+3,board);
         System.out.println(i);
      }
      k+=3;
    }
        return val;
    }

    public boolean isLoop(int k,int jstart,int end,char[][] board)
    {
        HashSet<Character> set = new HashSet<>();
          for(int i=k;i<k+3;i++)
        {
            for(int j=jstart;j<end;j++)
            {
        if(!set.contains(board[i][j]) && (board[i][j]>='1' && board[i][j]<='9'))
                {
                    set.add(board[i][j]);
                }
                else
                {
                    if(board[i][j]=='.')
                    {
                        continue;
                    }
                    else
                    {
                        return false;
                    }
                }
        }
        }
        return true;
    }

    
}
