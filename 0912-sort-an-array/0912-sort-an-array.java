class Solution {
    static void merge(int[] arr, int s, int e, int mid){
        int leftArrLen = mid-s+1;
        int rightArrLen = e-mid; 
        int[] leftArr = new int[leftArrLen];
        int[] rightArr = new int[rightArrLen];

        int k = s;
        for(int i = 0; i<leftArrLen; i++){
            leftArr[i] = arr[k];
            k++;
        }
        k = mid+1;
        for(int j = 0; j<rightArrLen; j++){
            rightArr[j] = arr[k];
            k++;
        }

        int i = 0;
        int j = 0;
        k = s;
        while(i<leftArrLen && j<rightArrLen){
            if(leftArr[i] < rightArr[j]){
                arr[k] = leftArr[i];
                i++;
                k++;
            }
            else{
                arr[k] = rightArr[j];
                j++;
                k++;
            }
        }

        while(i<leftArrLen){
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while(j<rightArrLen){
            arr[k] = rightArr[j];
            j++;
            k++;
        }

    }
    static void mergeSort(int[] nums, int s, int e){
        if(s >= e){
            return ;
        }

        int mid = s + (e-s)/2;
        mergeSort(nums, s, mid);
        mergeSort(nums, mid+1, e);
        merge(nums, s, e, mid);
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }
}