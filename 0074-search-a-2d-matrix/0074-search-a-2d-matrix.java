class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalrows = matrix.length;
        int totalColumns = matrix[0].length;
        int n = totalrows*totalColumns;
        int s = 0;
        int e = n-1;

        while(s <= e){
            int mid = s + (e-s)/2;
            int rowIndex = mid/totalColumns;
            int columnIndex = mid%totalColumns;

            if(matrix[rowIndex][columnIndex] == target){
                return true;
            }
            else if(matrix[rowIndex][columnIndex] > target){
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }

        return false;
    }
}