class Solution {
    static void solve(int[] candidates, List<List<Integer>> ans,int  target, List<Integer> output, int count, int k, int index){
        if(count > k){
            return;
        }
        if(count==k && target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        if(index >= candidates.length){
            return;
        }
        if(target < 0){
            return;
        }

        output.add(candidates[index]);
        solve(candidates, ans, target-candidates[index], output, count+1, k, index+1);
        output.remove(output.size()-1);
        solve(candidates, ans, target, output, count, k, index+1);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] candidates = {1,2,3,4,5,6,7,8,9};
        int count = 0;
        int target = n;
        int index = 0;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        solve(candidates, ans, target, output, count, k, index);
        return ans;
    }
}