class Solution {
    public String reversePrefix(String word, char ch) {
        int h=word.indexOf(ch);
        if(h==-1){
            return word;
        }
        int l=0;
        char[] s=word.toCharArray();
        while(l<h){
            char c=s[l];
            s[l]=s[h];
            s[h]=c;
            l++;
            h--;
        }
        return new String(s);
    }
}