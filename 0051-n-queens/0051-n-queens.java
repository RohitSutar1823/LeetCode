class Solution {
    static boolean isSafeToPlace(char[][] board, int n, int rowIndex, int colIndex){
        int row = rowIndex;
        int col = colIndex-1;
        while(col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            col--;
        }

        row = rowIndex-1;
        col = colIndex-1;

        while(row>=0 && col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row--;
            col--;
        }
        row = rowIndex+1;
        col = colIndex-1;  

        while(row<n && col>=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row++;
            col--;
        }


        return true;
    }
    static void solve(char[][] board, int n, int colIndex, List<List<String>> ans){
        if(colIndex >= n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i<n; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        for(int rowIndex = 0; rowIndex<n; rowIndex++){
            if(isSafeToPlace(board, n, rowIndex, colIndex)){
                board[rowIndex][colIndex] = 'Q';
                solve(board, n, colIndex+1, ans);
                board[rowIndex][colIndex] = '.';
            }


        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i = 0; i<n; i++){
            Arrays.fill(board[i], '.');
        }
        int colIndex = 0;
        solve(board, n, colIndex, ans);

        return ans;
    }
}