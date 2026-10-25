class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        for(int i = 0; i<n; i++){
            if(nums[i]<pivot){
                ans.add(nums[i]);
            }
        }
        for(int i = 0; i<n; i++){
            if(nums[i] == pivot){
                ans.add(nums[i]);
            }
        }
        for(int i = 0; i<n; i++){
            if(nums[i]>pivot){
                ans.add(nums[i]);
            }
        }

        for(int i = 0; i<n; i++){
            nums[i] = ans.get(i);
        }

        return nums;
    }
}