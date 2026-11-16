class Solution {
    public int compareVersion(String version1, String version2) {
        String[] str1 = version1.split("\\.");
        String[] str2 = version2.split("\\.");
        int n = Math.max(str1.length, str2.length);

        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        
        for(int i = 0; i<n; i++){
            if(i < str1.length){
                arr1[i] = Integer.parseInt(str1[i]);
            }
            
            if(i < str2.length){
                arr2[i] = Integer.parseInt(str2[i]);
            }
          
        }

        int i = 0;

        while(i < n){

            if(arr1[i] > arr2[i]){
                return 1;
            }

            if(arr1[i] < arr2[i]){
                return -1;
            }

            i++;
        }

        return 0;
    }
}