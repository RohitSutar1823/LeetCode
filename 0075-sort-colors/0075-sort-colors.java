class Solution {
    static int partition(int[] nums, int s, int e){
        int count = 0;
        for(int i = s+1; i<=e; i++){
            if(nums[i]<=nums[s]){
                count++;
            }
        }

        int pivotIndex = s + count;
        int temp = nums[pivotIndex];
        nums[pivotIndex] = nums[s];
        nums[s] = temp;

        int i = s;
        int j = e;
        while(i<pivotIndex && j>pivotIndex){
            while(i<pivotIndex && nums[i]<=nums[pivotIndex]){
                i++;
            }
            
            while(j>pivotIndex && nums[j]>nums[pivotIndex]){
                j--;
            }
            if(i<pivotIndex && j>pivotIndex){

            
                temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
                j--;
            }
        }

        return pivotIndex;
    }

    static void quickSort(int[] nums, int s, int e){
        if(s>=e){
            return;
        }

        int pivotIndex = partition(nums, s, e);
        quickSort(nums, s, pivotIndex-1);
        quickSort(nums, pivotIndex+1, e);
    }

    public void sortColors(int[] nums) {
        int s = 0;
        int e = nums.length-1;
        quickSort(nums, s, e);
    }
}