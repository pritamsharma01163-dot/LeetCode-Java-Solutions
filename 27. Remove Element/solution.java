class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        int first=0;
        
        for(int second=0;second<nums.length;second++){
            if(nums[second]!=val){
                nums[first]=nums[second];
                first++;
                count++;
            } 
        }
        return count;
    }
}