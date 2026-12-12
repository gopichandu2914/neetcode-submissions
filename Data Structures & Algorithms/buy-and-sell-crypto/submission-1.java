class Solution {
    public int maxProfit(int[] prices) {
    //    int maxprofit =0;
    //    for(int i=0;i<prices.length;i++)
    //    {
    //     for(int j=i+1;j<prices.length;j++)
    //     {
    //         maxprofit =Math.max(maxprofit,prices[j]-prices[i]);
    //     }
    //    }
    //    return maxprofit;



   int maxprofit =0;
   int minval =Integer.MAX_VALUE;

   for(int price:prices)
   {
    minval = Math.min(minval,price);
    maxprofit =Math.max(maxprofit,price-minval);
   }
   return maxprofit;






    }
}
