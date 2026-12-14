class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int profit=0;
        int maxp=0;
        for(int i=1;i<prices.length;i++){
            profit=prices[i]-min;
            maxp=Math.max(profit,maxp);
            min=Math.min(prices[i],min);
           
        }
         return maxp;
    }
}