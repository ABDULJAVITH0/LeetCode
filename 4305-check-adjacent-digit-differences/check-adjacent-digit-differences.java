class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        boolean isit=true;
        for(int i=1;i<s.length();i++){
            int diff=Math.abs((s.charAt(i-1)-'0')-(s.charAt(i)-'0'));
            if(diff>2){
                isit=false;
            }
        }
        return isit;
    }
}