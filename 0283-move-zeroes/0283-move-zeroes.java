class Solution {
    public void moveZeroes(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int zeroNo = 0;
        for(int i = 0; i<n; i++){
            if(nums[i] == 0){
                zeroNo++;
            }
            else{
                ans.add(nums[i]);
            }
        }

        while(zeroNo > 0){
            ans.add(0);
            zeroNo--;
        }

        for(int i = 0; i<n; i++){
            int val = ans.get(i);
            nums[i] = val;
        }
    }
}