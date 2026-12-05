class Solution {
    public int maxProfit(int[] prices) {
        int minsofar = prices[0];
        int maxprofit = 0;
        for(int i = 0; i < prices.length; i++){
            if(minsofar > prices[i]) minsofar = prices[i];
            maxprofit = Math.max(prices[i] - minsofar, maxprofit);
        }
        return maxprofit;
    }
}
