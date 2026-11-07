class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        int count = 0;
        Arrays.sort(nums);
        if(n == 1){
            return nums[0];
        }
        int i = 0;
        int j = n-1;
        while(i<=j){
            if(nums[i] != nums[i+1]){
                return nums[i];
            }
            if(nums[j] != nums[j-1]){
                return nums[j];
            }

            i = i+2;
            j = j-2;

        }
        return 0;
    }
}