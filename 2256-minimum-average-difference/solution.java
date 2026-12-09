/*
 * Problem: Minimum Average Difference (LeetCode #2256)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 4 ms (Beats 97.66%)
 * Memory: 92.3 MB (Beats 35.17%)
 * Solved At: 2026-12-09 20:20:36 IST
 * Link: https://leetcode.com/problems/minimum-average-difference/
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int ans = 0;
        long pre = 0;
        long min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            pre += nums[i];
            long left = pre / (i + 1);
            long right = (i == n - 1) ? 0 : (sum - pre) / (n - i - 1);
            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}