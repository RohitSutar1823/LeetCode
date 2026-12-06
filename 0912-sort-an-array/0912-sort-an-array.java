class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }

    private void merge(int[] arr, int start, int mid, int end) {
        int[] left = new int[mid - start + 1];
        int[] right = new int[end - mid];

        System.arraycopy(arr, start, left, 0, left.length);
        System.arraycopy(arr, mid + 1, right, 0, right.length);

        int leftIndex = 0;
        int rightIndex = 0;
        int index = start;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (left[leftIndex] <= right[rightIndex]) {
                arr[index++] = left[leftIndex++];
            } else {
                arr[index++] = right[rightIndex++];
            }
        }

        while (leftIndex < left.length) {
            arr[index++] = left[leftIndex++];
        }

        while (rightIndex < right.length) {
            arr[index++] = right[rightIndex++];
        }
    }
}
