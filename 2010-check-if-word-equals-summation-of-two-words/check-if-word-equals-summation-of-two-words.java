class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        String s1="";
        String s2="";
        String s3="";
        for(int i=0;i<firstWord.length();i++){
            int num=firstWord.charAt(i)-'a';
            s1+=String.valueOf(num);
        }
        for(int j=0;j<secondWord.length();j++){
            int n=secondWord.charAt(j)-'a';
            s2+=String.valueOf(n);
        }
        for(int k=0;k<targetWord.length();k++){
            int m=targetWord.charAt(k)-'a';
            s3+=String.valueOf(m);
        }
        return Integer.parseInt(s1)+Integer.parseInt(s2)==Integer.parseInt(s3);
    }
}