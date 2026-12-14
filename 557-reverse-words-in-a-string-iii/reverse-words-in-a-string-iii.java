class Solution {
    public String reverseWords(String s) {
        String[] str=s.split(" ");
        int n=str.length;
        for(int i=0;i<n;i++){
            char[] ch=str[i].toCharArray();
            int l=0;
            int h=ch.length-1;
            while(l<h){
                char temp=ch[l];
                ch[l]=ch[h];
                ch[h]=temp;
                l++;
                h--;
            }
            str[i]=new String(ch);

        }
        return String.join(" ",str);
    }
}