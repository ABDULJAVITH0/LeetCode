class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String str="";
        for(int i=0;i<words.length;i++){
            int sum=0;
            String s=words[i];
            for(int j=0;j<s.length();j++){
                char ch=s.charAt(j);
                sum+=weights[(ch-'a')];
            }
            str+=(char)('z'-(sum%26));
        }
        return str;
    }
}