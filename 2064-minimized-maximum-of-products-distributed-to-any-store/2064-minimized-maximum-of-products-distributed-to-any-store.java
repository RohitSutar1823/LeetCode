class Solution {
    static boolean isValidAns(int n,int[] quantities,int mid){
        int neededStore = 0;
        for(int i = 0; i < quantities.length; i++){
            neededStore = neededStore + quantities[i]/mid;
            if(quantities[i]%mid>0){
                neededStore++;
            }
            if(neededStore > n){
            return false;
            }
        }
            return true;
        
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int s = 1;
        int max = -1;;
        for(int i = 0; i < quantities.length; i++){
            if(quantities[i] > max){
                max = quantities[i];
            }
        }
        int e = max;
        int ans = -1;

        while(s <= e){
            int mid = s + (e-s)/2;
            if(isValidAns(n,quantities,mid)){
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