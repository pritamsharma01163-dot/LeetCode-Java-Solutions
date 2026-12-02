class Solution {
    public List<List<Integer>> generate(int numRows) {
        int n= numRows;
        List<List<Integer>> triangle= new ArrayList<>();
       for(int i=0;i<n;i++){
        List<Integer> row= new ArrayList<>();
        row.add(1);// pehla 1
        if(i>0){
            List<Integer> prev=triangle.get(i-1);
            for(int j=1;j<i;j++){
                row.add(prev.get(j-1)+prev.get(j));// upar ke do ka sum
            }
            row.add(1);// aakhri 1
        }
        triangle.add(row);
       }
       return triangle;
    }
}