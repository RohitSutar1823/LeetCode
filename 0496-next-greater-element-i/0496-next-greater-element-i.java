class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] ans = new int[m];
        int index = 0;
        for(int i = 0; i<m; i++){
            ans[i] = -1;
        }

        for(int i = 0; i<m; i++){
            int right = 0;
            for(int j = 0; j<n; j++){
                if(nums2[j] == nums1[i]){
                    right++;
                }
                if(nums2[j] > nums1[i] && right>0){
                    ans[i] = nums2[j];
                    break;
                }
                else{
                    ans[i] = -1;
                }
            }
        }

        return ans;
    }
}