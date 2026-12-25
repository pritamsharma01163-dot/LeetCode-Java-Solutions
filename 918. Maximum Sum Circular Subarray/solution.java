class Solution {
    public int maxSubarraySumCircular(int[] nums) {
       int prefixsum=0;
       int totalsum=0;
       int minprefix=0;
       int maxprefix=0;
       int maxsum=Integer.MIN_VALUE;
        int minsum=Integer.MAX_VALUE;
        for(int num: nums){
            prefixsum+= num;
            totalsum+=num;
            maxsum=Math.max(maxsum,prefixsum-minprefix);
            minprefix=Math.min(minprefix,prefixsum);
 minsum=Math.min(minsum,prefixsum-maxprefix);
            maxprefix=Math.max(maxprefix,prefixsum);


        }
        if(maxsum<0){
            return maxsum;

        }
        int circularmax= totalsum-minsum;
        return Math.max(maxsum,circularmax);
    }
}