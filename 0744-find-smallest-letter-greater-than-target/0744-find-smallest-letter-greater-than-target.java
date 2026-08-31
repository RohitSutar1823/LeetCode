class Solution {
    static int getUpperBound(char[] arr, int target){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(arr[mid]>target){
                ans = mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }
        return ans;
    }
    public char nextGreatestLetter(char[] letters, char target) {
        int ans = getUpperBound(letters, target);
        if(ans == letters.length){
            return letters[0];
        }

        return letters[ans];
    }
}