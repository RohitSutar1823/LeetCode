class Solution {
    static boolean isValidAns(int[] piles, int h, long mid){
        int n = piles.length;
        long hour = 0;
        for(int i = 0; i < n; i++){
            if(mid >= piles[i]){
                hour++;
            }
            else if(piles[i]%mid == 0){
                hour = hour + piles[i]/mid;
            }
            else{
                hour = hour + piles[i]/mid + 1;
            }
            
            if(hour > h){
                return false;
            }
        }

        return true;

    }
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        long s = 1;
        long max = -1;
        for(int i = 0; i<n; i++){
            if(piles[i] > max){
                max = piles[i];
            }
        }
        long e = max;
        int ans = -1;

        while(s <= e){
            long mid = s + (long)(e-s)/2;
            if(isValidAns(piles, h, mid)){
                ans = (int)mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }

        return ans;
    }
}