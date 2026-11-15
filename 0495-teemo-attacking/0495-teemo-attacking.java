class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;
        int n = timeSeries.length;
        for(int i = 0; i<n-1; i++){
            int diff = timeSeries[i+1]-timeSeries[i];
            if(diff < duration){
                total = total + diff;
            }
            else{
                total = total + duration;
            }
        }

        if(n > 0){
            total = total + duration;
        }

        return total;
    }
}