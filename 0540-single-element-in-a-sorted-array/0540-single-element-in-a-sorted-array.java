class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n-1;

        while(s <= e){
            int mid = s + (e-s)/2;
            if(s == e){
                return nums[s];
            }

            if(mid == 0 && nums[mid]!=nums[mid+1]){
                return nums[mid];
            }
            if(mid == n-1 && nums[mid]!=nums[mid-1]){
                return nums[mid];
            }        
            if(mid-1>=0 && mid+1<n && nums[mid]!=nums[mid+1] && nums[mid]!=nums[mid-1]){
                return nums[mid];
            }

            if((mid-1>=0 && mid+1<n && nums[mid]!=nums[mid-1]) && (nums[mid]==nums[mid+1])){
                if(mid%2==0){
                    s = mid+1;
                }
                else{
                    e = mid-1;
                }
            }
            else{
                if(mid%2==0){
                    e = mid - 1;
                }
                else{
                    s = mid+1;
                }
            }
        }

        return 0;
    }
}