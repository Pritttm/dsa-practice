class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int maxprofit=0;
        for(int i=1;i<prices.length;i++){
            buy=Math.min(buy,prices[i]);
            maxprofit=Math.max(prices[i]-buy,maxprofit);
        }
        return maxprofit;
    }
}