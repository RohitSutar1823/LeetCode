class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                continue;
            }

            int num = s.charAt(i) - '0';

            if(num > largest){
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest && num!= largest){
                secondLargest = num;
            }
        }

        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }
}