class Solution {
    static int getLowerBound(int[] arr, int target){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(arr[mid]>=target){
                ans = mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        } 
        return ans;
    }
    static int getUpperBound(int[] arr, int target){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(arr[mid]>target){
                ans = mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int firstPos = getLowerBound(nums, target);
        if(firstPos == nums.length || nums[firstPos]!=target){
            return new int[]{-1,-1};
        }
        int lastPos = getUpperBound(nums, target) - 1;
       // int[] ans = new int[2];
       int[] ans = {firstPos, lastPos};
        return ans;
    }
}