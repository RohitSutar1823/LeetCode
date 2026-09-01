class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int value : nums){
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        for(int value : nums){
            if(map.get(value) > 1){
                return true;
            }
        }

        return false;
    }
}