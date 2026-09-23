class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalRows = matrix.length;
        int totalColumns = matrix[0].length;

        for(int i = 0; i<totalRows; i++){
            int s = 0;
            int e = totalColumns - 1;
            while(s <= e){
                int mid = s + (e-s)/2;
                if(matrix[i][mid] == target){
                    return true;
                }
                else if(matrix[i][mid] > target){
                    e = mid - 1;
                }
                else{
                    s = mid + 1;
                }
            }
        }

        return false;
        
    }
}