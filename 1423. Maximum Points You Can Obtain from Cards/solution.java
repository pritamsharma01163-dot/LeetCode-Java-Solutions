class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int windowSize=n-k;
        int totalSum=0;
        for(int x: cardPoints){
            totalSum+=x;
        }
        if(windowSize==0){
            return totalSum;
        }
        // iss question meh hum beech eh se nhi uta skte isliye windowsize=n-k liya hai 
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<windowSize;i++){
            sum+=cardPoints[i];
        }
        max=Math.max(max,sum);
        for(int i=windowSize;i<cardPoints.length;i++){
            sum=sum-cardPoints[i-windowSize]+cardPoints[i];
            max=Math.min(max,sum);
        }
        return totalSum-max;
    }
}