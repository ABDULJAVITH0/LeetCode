class Solution {
    public int countPoints(String rings) {
        int[] rods=new int[10];
        for(int i=0;i<rings.length();i+=2){
            char colour=rings.charAt(i);
            int n=rings.charAt(i+1)-'0';
            if(colour=='B'){
                rods[n] |=1;
            }
            else if(colour=='R'){
                rods[n] |=2;
            }
            else if(colour=='G'){
                rods[n] |=4;
            }
        }
        int count=0;
        for(int i:rods){
            if(i==7){
                count++;
            }
        }
        return count;
    }
}