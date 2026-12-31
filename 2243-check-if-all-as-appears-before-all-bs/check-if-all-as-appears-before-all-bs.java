class Solution {
    public boolean checkString(String s) {
        boolean isit=true;
        for(int i=1;i<s.length();i++){
            char c1=s.charAt(i-1);
            char c2=s.charAt(i);
            if(c1=='b'&&c2=='a'){
                isit=false;
            }
        }
        return isit;
    }
}