/*
 * Problem: Maximum Product of Three Elements After One Replacement (LeetCode #3732)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5 ms (Beats 94.50%)
 * Memory: 96.3 MB (Beats 88.07%)
 * Solved At: 2026-12-12 19:26:07 IST
 * Link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 */

class Solution {
    public long maxProduct(int[] nums) {
        long first =0;
        long second =0;

        for(int num : nums) {
            long val = Math.abs((long)num);

            if(val >= first) {
                second = first;
                first = val;
            }else if(val > second) {
                second = val;
            }
        }
        return first * second * 100000L;
    }
}