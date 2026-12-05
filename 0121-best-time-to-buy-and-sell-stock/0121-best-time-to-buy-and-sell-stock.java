class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int minPrice = prices[0];
        int profit = 0 ; int MaxProfit = 0;
        for(int i = 0 ; i < prices.length ; i++)
        {
            if(minPrice > prices[i])
            {
                minPrice = prices[i];
            }
            profit = prices[i] - minPrice;
            MaxProfit = Math.max(profit,MaxProfit); 
        }
        return MaxProfit;
    }
}