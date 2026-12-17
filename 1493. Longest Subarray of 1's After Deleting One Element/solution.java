class Solution {
    public int longestSubarray(int[] nums) {
       
        int left=0;
        int zeroCount=0;
        int max=0;
        for(int right=0;right<nums.length;right++){
           if(nums[right]==0){
            zeroCount++;
           }
            while(zeroCount>1){
              if(nums[left]==0){
            zeroCount--;
           }  
           left++;
            }
            int length=right-left+1;
            max=Math.max(max,length-1);
        }
        return max;
    }
}