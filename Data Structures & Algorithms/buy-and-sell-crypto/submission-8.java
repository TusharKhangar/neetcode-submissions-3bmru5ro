class Solution {
    public int maxProfit(int[] prices) {
        int minsofar = Integer.MAX_VALUE;
        int maxprofit = 0;
        for(int i : prices){
            if(minsofar > i) minsofar = i;
            maxprofit = Math.max(maxprofit, i - minsofar);
        }
        return maxprofit;
    }
}
