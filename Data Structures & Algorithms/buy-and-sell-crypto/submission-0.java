class Solution {
    public int maxProfit(int[] prices) {
       int minBuy=Integer.MAX_VALUE;
       int maxProfit=0;

       for(int i=0;i<prices.length;i++)
       {
        if(prices[i]<minBuy)
        {
            minBuy=prices[i];
        }

        int profit=prices[i]-minBuy;

        if(profit>maxProfit)
        {
            maxProfit=profit;
        }

       } 

       return maxProfit;
    }
}
