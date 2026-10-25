class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] ans = new int[nums.length];
        int n = nums.length;
        int index = 0;
        for(int i = 0; i<n; i++){
            if(nums[i]<pivot){
                ans[index++] = nums[i];
            }
        }
        for(int i = 0; i<n; i++){
            if(nums[i] == pivot){
                ans[index++] = nums[i];
            }
        }
        for(int i = 0; i<n; i++){
            if(nums[i]>pivot){
                ans[index++] = nums[i];
            }
        }

        return ans;
    }
}