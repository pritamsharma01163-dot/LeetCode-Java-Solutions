class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set= new HashSet<>();
        for(int num : nums){
            set.add(num);

        }
        int maxLength=0;
        // find sequence starting point
        for(int num: set){
            if(!set.contains(num-1)){
                int current= num;
                int count=1;
                // Step 3: Count consecutive elements
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                maxLength=Math.max(maxLength,count);
                            }
        }
        return maxLength;
    }
}