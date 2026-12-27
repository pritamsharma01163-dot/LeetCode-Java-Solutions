class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        /**\[
SubarrayOddCount = CurrentPrefix - PreviousPrefix
\]

Humein chahiye:
\[
CurrentPrefix - PreviousPrefix = k
\]

Rearrange karne par:
\[
PreviousPrefix = CurrentPrefix-k
\] */
/** isme hum prefix sum meh tb hi add krege agr elemt odd hai toh nhi toh unchanged */

Map<Integer,Integer> map= new HashMap<>();
map.put(0,1);
int prefixSum=0;
int count=0;
for(int num: nums){
    if( num%2 !=0){
        prefixSum++;
    }
    int required=prefixSum-k;
    count+=map.getOrDefault(required,0);
    map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
}
return count;


    }
}