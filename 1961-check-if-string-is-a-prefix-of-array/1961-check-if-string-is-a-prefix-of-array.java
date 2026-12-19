class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i<words.length; i++){
            ans.append(words[i]);
            if(s.equals(ans.toString())){
                return true;
            }
        }

        return false;

        
    }
}