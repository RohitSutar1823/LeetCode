class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int rows = mat.length;
        int columns = mat[0].length;
        int[] ans = new int[2];
        int maxCount = -1;

        for(int i = 0; i<rows; i++){
            int count = 0;
            for(int j = 0; j<columns; j++){
                if(mat[i][j] == 1){
                    count++;
                }
            }
            if(count > maxCount){
                maxCount  = count;
                ans[0] = i;
                ans[1] = count;
            }
        }

        return ans;
    }
}