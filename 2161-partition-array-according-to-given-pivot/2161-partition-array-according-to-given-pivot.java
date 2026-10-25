class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int[] ans = new int[n];
        int i = 0;
        int j = n-1;
        int left = 0;
        int right = n-1;
        while(i<n && j>=0){
            if(nums[i]<pivot){
                ans[left++] = nums[i];
            }
            i++;
            if(nums[j]>pivot){
                ans[right--] = nums[j];
            }
            j--;
        }

        while(left<=right){
            ans[left++] = pivot;
        }

        return ans;
    }
}
