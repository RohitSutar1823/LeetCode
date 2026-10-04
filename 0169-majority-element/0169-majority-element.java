class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> freq = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i<n; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i],0)+1);
        }

        int max = 0;
        int ans = -1;
        for(int i = 0; i<n; i++){
            if(freq.get(nums[i]) > max){
                ans = nums[i];
                max = freq.get(nums[i]);
            }
        }

        return ans;
    }
}