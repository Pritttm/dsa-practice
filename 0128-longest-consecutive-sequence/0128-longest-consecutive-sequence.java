class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }

        int ans=0;
        for(int num:set){
            if(!set.contains(num-1)){
                int count=0;
                int curr=num-1;
                while(set.contains(curr+1)){
                    curr+=1;
                    count++;
                }
                ans=Math.max(ans,count);
            }
        }
        return ans;
    }
}