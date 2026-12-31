class Solution {
    public int equalPairs(int[][] grid) {
        /** isme hash map use karenge jo phle matrix ki row  aur unkli frequency store krega then uske baad hum column wise traverse krege agr same hua toh ek count maintain krege aur uss increase krte rahege aur lastr emh usse return krdenge*/
        int n= grid.length;
        HashMap<String,Integer> map= new HashMap<>();
         // Step 1: Store rows in HashMap
        for(int i=0;i<n;i++){
            StringBuilder key= new StringBuilder();
            for(int j=0;j<n;j++){
                key.append(grid[i][j]).append("#");

            }
            String rowKey=key.toString();
            map.put(rowKey,map.getOrDefault(rowKey,0)+1);

        }
        int count=0;
         // Step 2: Traverse columns
          for(int j=0;j<n;j++){
            StringBuilder key= new StringBuilder();
            for(int i=0;i<n;i++){
                key.append(grid[i][j]).append("#");

            }
            String columnKey=key.toString();
            // Step 3: Check matching rows
            count+=map.getOrDefault(columnKey,0);
          }
return count;
    }
}