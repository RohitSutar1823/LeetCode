class Solution {
    static int fibno(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }

        return fibno(n-2)+fibno(n-1);
    }
    public int fib(int n) {
        return fibno(n);
    }
}