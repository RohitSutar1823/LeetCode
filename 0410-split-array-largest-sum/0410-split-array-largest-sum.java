class Solution {

    static boolean isValid(int[] nums, int k, int mid){
        int studentCount = 1;
        int pages = 0;
        int n = nums.length;
        for(int i = 0; i<n; i++){
            if(pages + nums[i] <= mid){
                pages = pages + nums[i];
            }
            else{
                studentCount++;
                if(nums[i] > mid || studentCount > k){
                    return false;
                }
                else{
                    pages = 0;
                    pages = pages + nums[i];
                }
            }
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        if(nums.length < k){
            return -1;
        }
        int s = 0;
        int n = nums.length;
        int sum = 0;
        int ans = -1;
        for(int i = 0; i < n; i++){
            sum = sum + nums[i];
        }
        int e = sum;

        while(s <= e){
            int mid = s + (e-s)/2;
            if(isValid(nums,k,mid)){
                ans = mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }

        return ans;
        
    }
}