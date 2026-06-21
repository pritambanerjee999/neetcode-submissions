class Solution {
    public int maxProfit(int[] prices) {
        int localMinima = prices[0];
        int maxProfit = 0;
        for(int i = 1; i < prices.length; i++) {
            localMinima = Math.min(localMinima, prices[i]);
            maxProfit = Math.max(prices[i] - localMinima, maxProfit);
        }
        return maxProfit;
    }
}
