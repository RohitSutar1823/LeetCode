class Solution {
    static void solve(List<Integer> num, List<Integer> output, List<List<Integer>> ans){
        if(num.size()==0){
            ans.add(new ArrayList<>(output));
        }

        for(int i = 0; i<num.size(); i++){
            int ch = num.get(i);
            num.remove(i);
            output.add(ch);
            solve(num, output, ans);
            output.remove(output.size()-1);
            num.add(i, ch);
        }

    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        List<Integer> num = new ArrayList<>();
        for(int val: nums){
            num.add(val);
        }
        solve(num, output, ans);
        return ans;
    }
}