class Solution {
    public int maxProfit(int[] prices) {
        int l=0,r=1;
        int maxprofit=0;
        if(prices.length==0 || prices.length==1) 
            return 0;

        while(r<prices.length){
            int profit=prices[r]-prices[l];
            maxprofit=profit>maxprofit?profit:maxprofit;
            if(prices[r]<prices[l]){
                l=r;
            }
            r++;
        }
        return maxprofit;
    }
}
