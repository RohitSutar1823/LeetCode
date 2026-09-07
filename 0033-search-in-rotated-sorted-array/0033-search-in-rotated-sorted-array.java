class Solution {

    static int pivotIndex(int[] nums){
        int n = nums.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        if(nums[0] <= nums[n-1]){
            return -1;
        }
        while(s <= e){
            int mid = s + (e-s)/2;
            if(nums[mid] > nums[n-1]){
                ans = mid;
                s = mid + 1;
            }
            else if(nums[mid] <= nums[n-1]){
                e = mid - 1;
            }
        }
        return ans;
    }

    static int binarySearch(int[] nums, int s, int e, int target){
        int n = nums.length;
        while(s <= e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid] > target){
                e = mid - 1;
            }
            else if(nums[mid] < target){
                s = mid + 1;
            }
        }

        return -1;
    }


    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex =  pivotIndex(nums);
        int ans = -1;
        if(pivotIndex == -1){
            ans = binarySearch(nums, 0, n-1, target);
            return ans;
        }

        int firstArray1 = nums[0];
        int lastArray1 = nums[pivotIndex];
        int firstArray2 = nums[pivotIndex + 1];
        int lastArray2 = nums[n-1];
        if(target >= firstArray1 && target <= lastArray1){
            ans = binarySearch(nums, 0, pivotIndex, target);
            return ans;
        }
        else if(target >= firstArray2 && target <= lastArray2){
            ans = binarySearch(nums, pivotIndex+1, n-1, target);
            return ans;
        }

        return -1;
    }
}