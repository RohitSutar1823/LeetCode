class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> string1 = new HashMap<>();
        HashMap<Character, Integer> string2 = new HashMap<>();
        if(s.length() != t.length()){
            return false;
        }

        for(char value:s.toCharArray()){
            string1.put(value, string1.getOrDefault(value,0)+1);
        }
        for(char value:t.toCharArray()){
            string2.put(value, string2.getOrDefault(value,0)+1); 
        }
        int n = s.length();
        for(int i = 0; i<n; i++){
            if(!string2.containsKey(s.charAt(i))){
                return false;
            }
            else if(!(string1.get(s.charAt(i))).equals((string2.get(s.charAt(i))))){
                return false;
            }
        }
        return true;
    }
}