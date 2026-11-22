class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int a: nums1){
            for(int b: nums2){
                int sum = a+b;
                freq.put(sum, freq.getOrDefault(sum, 0)+1);
            }
        }

        int count = 0;

        for(int c: nums3){
            for(int d:nums4){
                int requiredSum = -(c+d);
                count = count + freq.getOrDefault(requiredSum, 0);
            }
        }

        return count;
    }
}