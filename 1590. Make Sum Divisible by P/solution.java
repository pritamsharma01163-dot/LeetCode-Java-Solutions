class Solution {
    public int minSubarray(int[] nums, int p) {
        /**Yaad rakhne wali baat
- Same remainder → beech ka subarray sum divisible by K.
- Different remainder → beech ka subarray sum divisible nahi hoga. */
    /** isme hum yeh conceppt lgayega ki aghr total sum divisible by p hai toh return 0 nhhi toh  
    hum prefix sum calculate kregeaur remainder ka formula hoga remainder =(prefixsum%p)
    then required calcukate jo ki hashmap meh stotre hoga yeh btayega 
    required=(remainder-target+p)%p
    fir hum check krege ki agr map meh required hai toh hum min length us ekrtege */
   long totalSum=0;
   for(int num: nums){
    totalSum+= num;

   }
   int target=(int)(totalSum%p);
   if(target==0){
    return 0;
   }
   Map<Integer,Integer> map=new HashMap<>();
   map.put(0,-1);
   long prefixSum=0;
   int minLength= nums.length;
   for(int i=0;i<nums.length;i++){
    prefixSum+= nums[i];
    int remainder=(int)(prefixSum%p);
    int required=(remainder-target+p)%p;
    if(map.containsKey(required)){
        minLength=Math.min(minLength,i-map.get(required));

    }
   map.put(remainder,i);

   }
return minLength== nums.length?-1:minLength;

    }
}