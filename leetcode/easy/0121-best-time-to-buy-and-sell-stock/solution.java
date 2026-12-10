class Solution {
    public int maxProfit(int[] prices) {
       int max_profit = 0;
       int min = prices[0];
       for(int i=0; i<prices.length;i++) {
         max_profit = Math.max(max_profit,prices[i] - min);
         if(prices[i] < min){
            min =prices[i];
         }
       }
        return max_profit;
    }
   
}