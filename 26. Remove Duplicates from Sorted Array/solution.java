class Solution {
    public int removeDuplicates(int[] nums) {
        int first=0;
        int count=0;
        if(nums.length==0){
            return 0;
        }
        for(int second=1;second<nums.length;second++){
            if(nums[second]!=nums[first]){
                first++;
                nums[first]=nums[second];
                
                
            }
        }
        return first+1;
    }
}