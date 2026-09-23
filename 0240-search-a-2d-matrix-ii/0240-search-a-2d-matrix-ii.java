class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalRows = matrix.length;
        int totalColumns = matrix[0].length;
        int row = 0;
        int column = totalColumns - 1;

        while(row < totalRows && column >= 0){
            if(matrix[row][column] == target){
                return true;
            }
            else if(matrix[row][column] > target){
                column--;
            }
            else{
                row++;
            }
        }

        return false;
    }
}