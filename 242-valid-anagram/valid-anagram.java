class Solution {
    public boolean isAnagram(String s, String t) {
        
        int n=s.length();
        int m=t.length();
        if(n!=m){
            return false;
        }
        char[] x=s.toCharArray();
        char[] y=t.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x,y);

        }
    }
