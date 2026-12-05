class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int max=0;
        for(int key:map.keySet()){
            max=Math.max(max,map.get(key));
        }
        int count=0;
        for(int key:map.keySet()){
            if(map.get(key)==max) count++;
        }
        return max*count;
    }
}