class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int sum=0;
        for(int i:map.keySet()){
            if(map.get(i)==1){
                sum+=i;
            }
        }
        return sum;
    }
}