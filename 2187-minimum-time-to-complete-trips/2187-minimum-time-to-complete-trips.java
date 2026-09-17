class Solution {
    static boolean isValidAns(int[] time, int totalTrips, long mid){
        int n = time.length;
        long currentTrip = 0;
        for(int i = 0; i < n; i++){
            currentTrip = currentTrip + mid/time[i];
        }

        if(currentTrip >= totalTrips){
            return true;
        }
        else{
            return false;
        }
    }
    public long minimumTime(int[] time, int totalTrips) {
        int n = time.length;
        long s = 0;
        long e = (long)time[n-1]*totalTrips;
        long ans = -1;

        while(s <= e){
            long mid = s + (e-s)/2;
            if(isValidAns(time, totalTrips, mid)){
                ans = mid;
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }

        return ans;
    }
}