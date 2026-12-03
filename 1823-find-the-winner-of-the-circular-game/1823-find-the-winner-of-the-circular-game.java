class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer>list=new ArrayList<>();

        for(int i=1;i<=n;i++){
            list.add(i);
        }
        int curr=0;
        while(list.size()>1){
            int removeindex=(curr+k-1) % list.size();
            list.remove(removeindex);

            curr=removeindex % list.size();
        }
        return list.get(0);
    }
}