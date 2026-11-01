class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        int n = nums.length;
        for(int i = 0; i<n; i++){
            int size = ans.size();
            for(int j = 0; j<size; j++){
                List<Integer> current= new ArrayList<>(ans.get(j));
                current.add(nums[i]);
                ans.add(current);

            }
        }

        return ans;
    }
}