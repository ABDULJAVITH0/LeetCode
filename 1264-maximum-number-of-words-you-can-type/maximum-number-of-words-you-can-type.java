class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        int count=0;
        String[] s=text.split(" ");
        for(String str:s){
            boolean isthat=true;
           for(int i=0;i<brokenLetters.length();i++){
            char c=brokenLetters.charAt(i);
            if(str.indexOf(c)!=-1){
                isthat=false;
                break;
            }
           }
           if(isthat){
            count++;
           }
        }  
        return count;
    }
}