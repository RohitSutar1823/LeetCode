class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return true;
        }
        int num = nums[0];
        for(int i = 0; i<n; i++){
            int required = n-1-i;
            if(num >= required){
                return true;
            }
            if(nums[i] > num){
                num = nums[i];
            }
            if(num == 0){
                return false;
            }
            num--;

        }

        if(num>=0){
            return true;
        }

        return false;

    }
}