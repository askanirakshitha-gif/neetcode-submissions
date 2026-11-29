class Solution {
    public boolean isValidSudoku(char[][] board) {
     Set<Character>[] rows= new HashSet[9];
     Set<Character>[] cols= new HashSet[9];
     Set<Character>[] square= new HashSet[9];

     for(int i=0;i<9;i++){
        rows[i]= new HashSet<>();
        cols[i]= new HashSet<>();
        square[i]= new HashSet<>();
     }
   for(int r=0;r<9;r++)
{
    for(int c= 0;c<9;c++){
char nums = board[r][c];
     int squareIndex= (r/3)*3 + (c/3);

     if(board[r][c]=='.'){
        continue;
     }

     if(rows[r].contains(nums)|| cols[c].contains(nums)||square[squareIndex].contains(nums)){
        return false;
     }
            rows[r].add(nums);
            cols[c].add(nums);
            square[squareIndex].add(nums);

    }
}     
return true ;
       }
       
    }

