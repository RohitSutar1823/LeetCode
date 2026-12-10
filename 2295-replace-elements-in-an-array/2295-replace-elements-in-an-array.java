class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<n; i++){
            map.put(nums[i], i);
        }

        for(int i = 0; i<operations.length; i++){
            int index = map.get(operations[i][0]);
            map.remove(nums[index]);
            nums[index] = operations[i][1];
            map.put(operations[i][1], index);
        }

        return nums;
    }
}