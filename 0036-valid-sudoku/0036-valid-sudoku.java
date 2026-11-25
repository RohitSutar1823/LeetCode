class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                char nums = board[i][j];
                if(nums == '.'){
                    continue;
                }
                String row = nums + " is in " + i + "row";
                String col = nums + " is in " + j + "col";
                String box = nums + " is in " + (i/3) + "-" + (j/3) + "box";

                if(!set.add(row) || !set.add(col) || !set.add(box)){
                    return false;
                }
            }

        }

        
        return true;
    }
}