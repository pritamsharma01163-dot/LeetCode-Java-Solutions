class Solution {
    public int numSubseq(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;
        long count=0;
         int MOD = 1_000_000_007;
        int n = nums.length;
// Precompute powers of 2
        Arrays.sort(nums);
       int[] pow= new int[n];
       pow[0]=1;
       for(int i=1;i<n;i++){
          pow[i] = (int)((2L * pow[i - 1]) % MOD);
       }
       while(left<=right){
        if(nums[left]+nums[right]<=target){
            count=(count+pow[right-left])%MOD;
            left++;
        } else{
            right--;
        }
       }
        return (int) count;
    }
}