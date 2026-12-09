class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<prices.length;i++) {
            if(min>prices[i]) min=prices[i];
            int profit=prices[i]-min;
            if(profit>max) max=profit;
        }
        return max;
    }
}
