class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] ans = new int[m];
        for(int i = 0; i<m; i++){
            ans[i] = -1;
        }

        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
               if(nums2[j] == nums1[i]){
                    for(int k = j+1; k<n; k++){
                        if(nums2[k] > nums1[i]){
                            ans[i] = nums2[k];
                            break;
                        }
                    }
                    break;
               }
            }
        }

        return ans;
    }
}