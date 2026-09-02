class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> setans = new HashSet<>();
        for(int value : nums1){
            set1.add(value);
        }

        for(int value : nums2){
            if(set1.contains(value)){
                setans.add(value);
            }
        }

        int[] ans = new int [setans.size()];

        int i = 0;
        for(int value : setans){
            ans[i] = value;
            i++;
        }

        return ans;
    }
}