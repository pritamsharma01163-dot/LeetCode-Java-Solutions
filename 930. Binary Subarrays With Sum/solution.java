class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        /**
Is problem ko Sliding Window se solve karne ke liye ek useful technique hai:
\[
\text{Exactly(goal)} = \text{AtMost(goal)} - \text{AtMost(goal-1)}
\]

Iska meaning:
- atMost(goal) → goal se less than or equal sum wale subarrays.
- atMost(goal-1) → goal se strictly less sum wale subarrays.
- Dono ka difference → exactly goal sum wale subarrays.
For example:
nums = [1,0,1,0,1]
goal = 2


- AtMost(2) = 14
- AtMost(1) = 10
Therefore:
\[
14-10=4
\]

Answer = 4.

         */
         return atMost(nums,goal)-atMost(nums,goal-1);

    }
    private int atMost(int []nums, int goal){
        if(goal<0){
            return 0;
        }
        int left=0;
        int sum=0;
        int count=0;
        for(int right=0;right< nums.length;right++){
            sum+=nums[right];
            while(sum>goal){
                sum-=nums[left];
                left++;

            }
            count+= right-left+1;
        }
        return count;
    }
}