class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums1){
            set.add(num);
        }
        HashSet<Integer> check= new HashSet<>();
        for(int s:nums2){
 if(set.contains(s)){
    check.add(s);
 }
        }
 int[] ans = new int[check.size()];

        int i = 0;

        for (int num : check) {
            ans[i++] = num;
        }

        return ans;
    }
}