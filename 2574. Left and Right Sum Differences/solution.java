class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int[] leftsum= new int[n];
        int[] rightsum= new int[n];
        int[] answer= new int[n];
        leftsum[0]=0;
        rightsum[n-1]=0;
        
         for(int j=1;j<leftsum.length;j++ ) {
            leftsum[j]=nums[j-1]+leftsum[j-1];
        }   
        for(int k=n-2;k>=0;k--){
            rightsum[k]=nums[k+1]+rightsum[k+1];
        }
        for(int l=0;l<n;l++){
            answer[l]=Math.abs(leftsum[l]-rightsum[l]);
        }
        
        return answer;
    }
}