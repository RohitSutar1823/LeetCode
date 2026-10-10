class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i = 0;
        int maxOne = 0;
        int ans = 0;
        for(int j = 0; j<nums.length; j++){
            if(nums[j] == 0){
                i = j+1;
            }

            maxOne = j - i + 1;
            ans = Math.max(ans, maxOne);
        }

        return ans;
    }
}