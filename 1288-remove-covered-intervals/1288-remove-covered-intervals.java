class Solution {
    public int removeCoveredIntervals(int[][] inter) {
        Arrays.sort(inter,(a,b)->{
            if(a[0]==b[0]){
                return Integer.compare(b[1],a[1]);
            }
            return Integer.compare(a[0],b[0]);
        });

        int start=inter[0][0];
        int end=inter[0][1];

        int count=0;
        for(int i=1;i<inter.length;i++){
            if(start<=inter[i][0] && end>=inter[i][1]){
                count++;
            }
            else{
                start=inter[i][0];
                end=inter[i][1];
            }
        }
        return inter.length-count;
    }
}