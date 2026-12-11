class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean valid= true;
        int n = board.length; //gives number of rows board[0].length gives coloumns
        int seen[] = new int[9];
        //check rows
        for(int i=0;i<n;i++){
            Arrays.fill(seen,0);
            for(int j=0;j<n;j++){
                char ch = board[i][j];
                if(ch!='.'){
                    int ele=(int)ch-'1';
                    if(seen[ele]==1) return false;
                    else if(seen[ele]==0) seen[ele]=1; 
                }
                else continue;
            }
        }
        //reset seen
        Arrays.fill(seen,0);
        //check coloumns
        for(int i=0;i<n;i++){
            Arrays.fill(seen,0);
            for(int j=0;j<n;j++){
                char ch = board[j][i];
                if(ch!='.'){
                    int ele=(int)ch-'1';
                    if(seen[ele]==1) return false;
                    else if(seen[ele]==0) seen[ele]=1; 
                }
                else continue;
            }
        }
        //reset seen
        Arrays.fill(seen,0);
        //check 3x3 grid
        for(int row=0;row<9;row+=3){
            for(int col=0;col<9;col+=3){ //iterates through grids 
                Arrays.fill(seen,0);
                for(int i=row;i<row+3;i++){
                    for(int j=col;j<col+3;j++){
                        char ch = board[j][i];
                        if(ch!='.'){
                            int ele=(int)ch-'1';
                            if(seen[ele]==1) return false;
                            seen[ele]=1; 
                        }
                    }
                }

            }
        }
        return valid; 
    }
}
