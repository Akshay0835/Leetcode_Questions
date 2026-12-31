class Solution {
    public int findCenter(int[][] edges) {
        int max=-1;
        for(int i=0;i<edges.length;i++){
            max=Math.max(max,Math.max(edges[i][0],edges[i][1]));
        }
        int count[]=new int[max+1];
        for(int i=0;i<edges.length;i++){
            count[edges[i][0]]++;
            count[edges[i][1]]++;
        }
        for(int i=1;i<=max;i++){
            if(count[i]==max-1){
                return i;
            }
        }
        return -1;
    }
}