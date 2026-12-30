class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //Top K elements kaise find karenge?
/**Top K elements kaise find karenge?
Iske liye PriorityQueue (Min Heap) use karenge.

Min Heap mein sabse kam frequency wala element top par rahega.

Hum HashMap ke elements ko PriorityQueue mein add karenge. */
HashMap<Integer,Integer> map=new HashMap<>();
for(int num: nums){
    map.put(num,map.getOrDefault(num,0)+1);

}
PriorityQueue<Integer>pq= new PriorityQueue<>((a,b)-> Integer.compare(map.get(a),map.get(b)));
for(int num: map.keySet()){
    pq.offer(num);
    if(pq.size()>k){
        pq.poll();
    }
}
int[] ans = new int[k];
for(int i=0;i<k;i++){
    ans[i]=pq.poll();
}
return ans;
    }
}