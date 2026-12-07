class Solution {
    static long merge(int[] arr, int s, int e, int mid) {
        long count = 0;
        int leftArrLen = mid - s + 1;
        int rightArrLen = e - mid;
        int[] leftArr = new int[leftArrLen];
        int[] rightArr = new int[rightArrLen];

        for (int i = 0; i < leftArrLen; i++) {
            leftArr[i] = arr[s + i];
        }
        for (int i = 0; i < rightArrLen; i++) {
            rightArr[i] = arr[mid + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = s;
        while (i < leftArrLen && j < rightArrLen) {
            if (leftArr[i] > rightArr[j]) {
                arr[k++] = rightArr[j++];
                count += leftArrLen - i;
            } else {
                arr[k++] = leftArr[i++];
            }
        }

        while (i < leftArrLen) {
            arr[k++] = leftArr[i++];
        }
        while (j < rightArrLen) {
            arr[k++] = rightArr[j++];
        }

        return count;
    }

    static long mergeSort(int[] arr, int s, int e) {
        if (s >= e) {
            return 0;
        }

        int mid = s + (e - s) / 2;
        long leftCount = mergeSort(arr, s, mid);
        long rightCount = mergeSort(arr, mid + 1, e);
        long mergeCount = merge(arr, s, e, mid);
        return leftCount + rightCount + mergeCount;
    }

    public long inversionCount(int[] arr) {
        return mergeSort(arr, 0, arr.length - 1);
    }
}