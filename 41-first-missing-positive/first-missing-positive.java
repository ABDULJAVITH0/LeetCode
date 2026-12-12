class Solution {
    public int firstMissingPositive(int[] nums) {
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
        arr[i]=nums[i];
        }
        Arrays.sort(arr);
        int target=1;
        for(int i:arr){
            if(i==target){
                target+=1;
            }
            else if(i>target){
                return target;
            }
        }
        return target;
    }
}