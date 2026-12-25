class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
    int m= matrix.length;
    int n= matrix[0].length;
    int count=0;
    //Row boundaries fix karna
    //Har possible top-bottom row combination consider kar rahe hain.
    for(int top=0;top<m;top++){
        int[] sum=new int[n];
        for(int bottom=top;bottom<m;bottom++){
            //column wise sum krna aur ek 1 d array bnnadena
            for(int col=0;col<n;col++){
                sum[col]+= matrix[bottom][col];

            }
            // prefixsum+hashmap
            Map<Integer,Integer> map= new HashMap<>();
            map.put(0,1);
            int prefixsum=0;
            for(int col=0;col<n;col++){
                prefixsum+=sum[col];
                count+= map.getOrDefault(prefixsum-target,0);
                map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);

            }
        }
    }   
    return count; 
    }
}