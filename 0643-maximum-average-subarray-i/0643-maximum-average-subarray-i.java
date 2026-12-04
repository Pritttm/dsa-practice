class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;

        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        double ans=(double) sum/k;

        for(int i=k;i<nums.length;i++){
            sum+=nums[i];
            sum-=nums[i-k];
            double avg=(double) sum/k;
            ans=Math.max(avg,ans);
        }
        return ans;
    }
}