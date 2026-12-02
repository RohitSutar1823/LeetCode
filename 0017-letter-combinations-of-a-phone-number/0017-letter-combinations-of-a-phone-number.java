class Solution {
    static void solve(String digits, int index, StringBuilder output, List<String> ans, String[] mapping){
        if(index >= digits.length()){
            ans.add(output.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String mapped = mapping[digit];

        for(int i = 0; i<mapped.length(); i++){
            output.append(mapped.charAt(i));
            solve(digits, index+1, output, ans, mapping);
            output.deleteCharAt(output.length()-1);
        }
         
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();
        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        int index = 0;
        solve(digits, index, output, ans, mapping);
        return ans;
    }
}