class Solution {
    public int[][] flipAndInvertImage(int[][] image){
        int n = image.length;

        for(int i = 0; i<n; i++){
            int s = 0;
            int e = n-1;
            while(s <= e){
                int temp = image[i][s];
                image[i][s] = 1 - image[i][e];
                image[i][e] = 1 - temp;
                s++;
                e--;
            }
        }

        return image;

    }
}