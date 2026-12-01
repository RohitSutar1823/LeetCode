class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n-1;

        while(s <= e){
            int mid = s + (e-s)/2;
            if(mid+1<n && nums[mid] < nums[mid+1]){
                s = mid +1;
            }
            else if(mid-1>=0 && nums[mid] < nums[mid-1]){
                e = mid - 1;
            }
            else{
                return mid;
            }
        }

        return -1;
    }

  
}
