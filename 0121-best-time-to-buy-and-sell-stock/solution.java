/*
 * Problem: Best Time to Buy and Sell Stock (LeetCode #121)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 2 ms (Beats 50.84%)
 * Memory: 93.5 MB (Beats 95.06%)
 * Solved At: 2026-12-06 11:25:23 IST
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 */

class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int buy = prices[0];
        int max = 0;

        for (int i = 1; i < n; i++) {
            if (buy < prices[i]) {
                max = Math.max(max, prices[i] - buy);
            } else {
                buy = prices[i];
            }
        }
        return max;
    }
}