class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sb = new StringBuilder(s);
        StringBuilder tb = new StringBuilder(t);

        while(sb.indexOf("#") != -1){ 
            int index = sb.indexOf("#");
            sb.deleteCharAt(index);
            if(index > 0){
                sb.deleteCharAt(index-1);
            }
        }

        while(tb.indexOf("#") != -1){ 
            int index = tb.indexOf("#");
            tb.deleteCharAt(index);
            if(index > 0){
                tb.deleteCharAt(index-1);
            }
        }

        return sb.toString().equals(tb.toString());


    }
}