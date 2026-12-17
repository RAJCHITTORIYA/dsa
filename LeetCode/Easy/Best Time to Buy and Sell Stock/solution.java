class Solution {
    public int maxProfit(int[] arr) {
        int n = arr.length;
        int profit = 0;
        int min = arr[0];
        for(int i = 0 ; i< n ; i++)
        {
            int diff = arr[i] - min;
            profit = Math.max(profit, diff);
            min = Math.min(min,arr[i]);

        }
        return profit;
        
    }
}