class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int answer[]= new int[n];
        for(int i=0;i<n-1;i++){
            int max=0;
            for(int j=i+1;j<n;j++){
                
                    max=Math.max(arr[j],max);
                
            }
            answer[i]=max;
        }
        answer[n-1]=-1;
        return answer;
    }
}