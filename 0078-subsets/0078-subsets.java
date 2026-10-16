class Solution {
    static void getAllSubsets(int[] nums, int index, List<Integer> current, List<List<Integer>> ans){
        if(index >= nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[index]);
        getAllSubsets(nums, index+1, current, ans);
        current.remove(current.size()-1);
        getAllSubsets(nums, index+1, current, ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int index = 0;
        getAllSubsets(nums, index, current, ans);
        return ans;
    }
}