class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n=nums.length;
        int answer[]= new int[n];
        // ab ek arraylist bnane lege jiske index[i] position pr nums[i] ki value store krdenge
        List<Integer> target= new ArrayList<>();
        for(int i=0;i<n;i++){
        target.add(index[i],nums[i]);
        }
        for(int i=0;i<n;i++){
            answer[i]=target.get(i);
        }
        return answer;
    }
}