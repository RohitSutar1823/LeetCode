class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int s = 0;
        int e = n-1;
        int firstPos = -1;
        int lastPos = -1;
        int[] ans = new int[2];

        while(s<=e){
        int mid = s + (e-s)/2;
        if(nums[mid] >= target){
            if(nums[mid] == target){
                firstPos = mid;
            }
            e = mid - 1;
        }
        else{
            s = mid + 1;
        }
        }

        s=0;
        e=n-1;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(nums[mid] <= target){
                if(nums[mid]==target){
                lastPos = mid;
                }
                s = mid + 1;
            }
            else{
                e = mid - 1;
            }
        }

        ans[0] = firstPos;
        ans[1] = lastPos;
        return ans; 
    }
}